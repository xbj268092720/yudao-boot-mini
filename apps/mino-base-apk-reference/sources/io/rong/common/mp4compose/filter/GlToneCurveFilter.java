package io.rong.common.mp4compose.filter;

import android.graphics.Point;
import android.graphics.PointF;
import android.opengl.GLES20;
import io.rong.common.rlog.RLog;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class GlToneCurveFilter extends GlFilter {
    private static final String FRAGMENT_SHADER = "precision mediump float;\n varying highp vec2 vTextureCoord;\n uniform lowp sampler2D sTexture;\n uniform mediump sampler2D toneCurveTexture;\n\n void main()\n {\n     lowp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n     lowp float redCurveValue = texture2D(toneCurveTexture, vec2(textureColor.r, 0.0)).r;\n     lowp float greenCurveValue = texture2D(toneCurveTexture, vec2(textureColor.g, 0.0)).g;\n     lowp float blueCurveValue = texture2D(toneCurveTexture, vec2(textureColor.b, 0.0)).b;\n\n     gl_FragColor = vec4(redCurveValue, greenCurveValue, blueCurveValue, textureColor.a);\n }";
    private static final String TAG = "GlToneCurveFilter";
    private PointF[] blueControlPoints;
    private ArrayList<Float> blueCurve;
    private PointF[] greenControlPoints;
    private ArrayList<Float> greenCurve;
    private PointF[] redControlPoints;
    private ArrayList<Float> redCurve;
    private PointF[] rgbCompositeControlPoints;
    private ArrayList<Float> rgbCompositeCurve;
    private final LinkedList<Runnable> runOnDraw;
    private int[] textures;
    private byte[] toneCurveByteArray;

    public GlToneCurveFilter(InputStream input) throws IOException {
        super("attribute highp vec4 aPosition;\nattribute highp vec4 aTextureCoord;\nvarying highp vec2 vTextureCoord;\nvoid main() {\ngl_Position = aPosition;\nvTextureCoord = aTextureCoord.xy;\n}\n", FRAGMENT_SHADER);
        this.textures = new int[1];
        PointF[] pointFArr = {new PointF(0.0f, 0.0f), new PointF(0.5f, 0.5f), new PointF(1.0f, 1.0f)};
        this.rgbCompositeControlPoints = pointFArr;
        this.redControlPoints = pointFArr;
        this.greenControlPoints = pointFArr;
        this.blueControlPoints = pointFArr;
        this.runOnDraw = new LinkedList<>();
        setFromCurveFileInputStream(input);
        setRgbCompositeControlPoints(this.rgbCompositeControlPoints);
        setRedControlPoints(this.redControlPoints);
        setGreenControlPoints(this.greenControlPoints);
        setBlueControlPoints(this.blueControlPoints);
    }

    @Override // io.rong.common.mp4compose.filter.GlFilter
    public void setup() {
        super.setup();
        GLES20.glGenTextures(1, this.textures, 0);
        GLES20.glBindTexture(3553, this.textures[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        while (!this.runOnDraw.isEmpty()) {
            this.runOnDraw.removeFirst().run();
        }
    }

    @Override // io.rong.common.mp4compose.filter.GlFilter
    public void onDraw() {
        int handle = getHandle("toneCurveTexture");
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.textures[0]);
        GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(this.toneCurveByteArray));
        GLES20.glUniform1i(handle, 3);
    }

    private void setFromCurveFileInputStream(InputStream input) throws IOException {
        try {
            short s = readShort(input);
            ArrayList arrayList = new ArrayList(s);
            for (int i = 0; i < s; i++) {
                int i2 = readShort(input);
                PointF[] pointFArr = new PointF[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    pointFArr[i3] = new PointF(readShort(input) * 0.003921569f, readShort(input) * 0.003921569f);
                }
                arrayList.add(pointFArr);
            }
            input.close();
            this.rgbCompositeControlPoints = (PointF[]) arrayList.get(0);
            this.redControlPoints = (PointF[]) arrayList.get(1);
            this.greenControlPoints = (PointF[]) arrayList.get(2);
            this.blueControlPoints = (PointF[]) arrayList.get(3);
        } catch (IOException e) {
            RLog.e(TAG, e.toString());
        }
    }

    private static short readShort(InputStream input) throws IOException {
        return (short) (input.read() | (input.read() << 8));
    }

    private void setRgbCompositeControlPoints(PointF[] points) {
        this.rgbCompositeControlPoints = points;
        this.rgbCompositeCurve = createSplineCurve(points);
        updateToneCurveTexture();
    }

    private void setRedControlPoints(PointF[] points) {
        this.redControlPoints = points;
        this.redCurve = createSplineCurve(points);
        updateToneCurveTexture();
    }

    private void setGreenControlPoints(PointF[] points) {
        this.greenControlPoints = points;
        this.greenCurve = createSplineCurve(points);
        updateToneCurveTexture();
    }

    private void setBlueControlPoints(PointF[] points) {
        this.blueControlPoints = points;
        this.blueCurve = createSplineCurve(points);
        updateToneCurveTexture();
    }

    private void runOnDraw(final Runnable runnable) {
        synchronized (this.runOnDraw) {
            this.runOnDraw.addLast(runnable);
        }
    }

    private void updateToneCurveTexture() {
        runOnDraw(new Runnable() { // from class: io.rong.common.mp4compose.filter.GlToneCurveFilter.1
            @Override // java.lang.Runnable
            public void run() {
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, GlToneCurveFilter.this.textures[0]);
                if (GlToneCurveFilter.this.redCurve.size() < 256 || GlToneCurveFilter.this.greenCurve.size() < 256 || GlToneCurveFilter.this.blueCurve.size() < 256 || GlToneCurveFilter.this.rgbCompositeCurve.size() < 256) {
                    return;
                }
                GlToneCurveFilter.this.toneCurveByteArray = new byte[1024];
                for (int i = 0; i < 256; i++) {
                    int i2 = i * 4;
                    float f = i;
                    GlToneCurveFilter.this.toneCurveByteArray[i2 + 2] = (byte) (((int) Math.min(Math.max(((Float) GlToneCurveFilter.this.blueCurve.get(i)).floatValue() + f + ((Float) GlToneCurveFilter.this.rgbCompositeCurve.get(i)).floatValue(), 0.0f), 255.0f)) & 255);
                    GlToneCurveFilter.this.toneCurveByteArray[i2 + 1] = (byte) (((int) Math.min(Math.max(((Float) GlToneCurveFilter.this.greenCurve.get(i)).floatValue() + f + ((Float) GlToneCurveFilter.this.rgbCompositeCurve.get(i)).floatValue(), 0.0f), 255.0f)) & 255);
                    GlToneCurveFilter.this.toneCurveByteArray[i2] = (byte) (((int) Math.min(Math.max(f + ((Float) GlToneCurveFilter.this.redCurve.get(i)).floatValue() + ((Float) GlToneCurveFilter.this.rgbCompositeCurve.get(i)).floatValue(), 0.0f), 255.0f)) & 255);
                    GlToneCurveFilter.this.toneCurveByteArray[i2 + 3] = -1;
                }
                GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(GlToneCurveFilter.this.toneCurveByteArray));
            }
        });
    }

    private ArrayList<Float> createSplineCurve(PointF[] points) {
        if (points == null || points.length <= 0) {
            return null;
        }
        PointF[] pointFArr = (PointF[]) points.clone();
        Arrays.sort(pointFArr, new Comparator<PointF>() { // from class: io.rong.common.mp4compose.filter.GlToneCurveFilter.2
            @Override // java.util.Comparator
            public int compare(PointF point1, PointF point2) {
                if (point1.x < point2.x) {
                    return -1;
                }
                return point1.x > point2.x ? 1 : 0;
            }
        });
        Point[] pointArr = new Point[pointFArr.length];
        for (int i = 0; i < points.length; i++) {
            PointF pointF = pointFArr[i];
            pointArr[i] = new Point((int) (pointF.x * 255.0f), (int) (pointF.y * 255.0f));
        }
        ArrayList<Point> arrayListCreateSplineCurve2 = createSplineCurve2(pointArr);
        if (arrayListCreateSplineCurve2 != null) {
            Point point = arrayListCreateSplineCurve2.get(0);
            if (point.x > 0) {
                for (int i2 = point.x; i2 >= 0; i2--) {
                    arrayListCreateSplineCurve2.add(0, new Point(i2, 0));
                }
            }
        }
        ArrayList<Float> arrayList = new ArrayList<>();
        if (arrayListCreateSplineCurve2 != null) {
            Point point2 = arrayListCreateSplineCurve2.get(arrayListCreateSplineCurve2.size() - 1);
            if (point2.x < 255) {
                int i3 = point2.x;
                while (true) {
                    i3++;
                    if (i3 > 255) {
                        break;
                    }
                    arrayListCreateSplineCurve2.add(new Point(i3, 255));
                }
            }
            Iterator<Point> it = arrayListCreateSplineCurve2.iterator();
            while (it.hasNext()) {
                Point next = it.next();
                Point point3 = new Point(next.x, next.x);
                float fSqrt = (float) Math.sqrt(Math.pow(point3.x - next.x, 2.0d) + Math.pow(point3.y - next.y, 2.0d));
                if (point3.y > next.y) {
                    fSqrt = -fSqrt;
                }
                arrayList.add(Float.valueOf(fSqrt));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[PHI: r0
  0x0081: PHI (r0v18 double) = (r0v14 double), (r0v15 double) binds: [B:20:0x007f, B:23:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ArrayList<Point> createSplineCurve2(Point[] points) {
        Point[] pointArr = points;
        ArrayList<Double> arrayListCreateSecondDerivative = createSecondDerivative(points);
        int i = 0;
        int size = arrayListCreateSecondDerivative != null ? arrayListCreateSecondDerivative.size() : 0;
        if (size < 1) {
            return null;
        }
        double[] dArr = new double[size];
        for (int i2 = 0; i2 < size; i2++) {
            dArr[i2] = arrayListCreateSecondDerivative.get(i2).doubleValue();
        }
        ArrayList<Point> arrayList = new ArrayList<>(size + 1);
        while (i < size - 1) {
            Point point = pointArr[i];
            int i3 = i + 1;
            Point point2 = pointArr[i3];
            int i4 = point.x;
            while (i4 < point2.x) {
                double d = (i4 - point.x) / (point2.x - point.x);
                double d2 = 1.0d - d;
                double d3 = point2.x - point.x;
                int i5 = size;
                Point point3 = point;
                ArrayList<Point> arrayList2 = arrayList;
                double d4 = (point.y * d2) + (point2.y * d) + (((d3 * d3) / 6.0d) * (((((d2 * d2) * d2) - d2) * dArr[i]) + ((((d * d) * d) - d) * dArr[i3])));
                double d5 = 255.0d;
                if (d4 > 255.0d) {
                    d4 = d5;
                } else {
                    d5 = 0.0d;
                    if (d4 < 0.0d) {
                    }
                }
                arrayList = arrayList2;
                arrayList.add(new Point(i4, (int) Math.round(d4)));
                i4++;
                size = i5;
                point = point3;
            }
            pointArr = points;
            i = i3;
        }
        if (arrayList.size() == 255) {
            arrayList.add(points[points.length - 1]);
        }
        return arrayList;
    }

    private static ArrayList<Double> createSecondDerivative(Point[] points) {
        int i;
        int length = points.length;
        if (length <= 1) {
            return null;
        }
        char c = 0;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 3);
        double[] dArr2 = new double[length];
        double[] dArr3 = dArr[0];
        dArr3[1] = 1.0d;
        double d = 0.0d;
        dArr3[0] = 0.0d;
        dArr3[2] = 0.0d;
        int i2 = 1;
        while (true) {
            i = length - 1;
            if (i2 >= i) {
                break;
            }
            Point point = points[i2 - 1];
            Point point2 = points[i2];
            int i3 = i2 + 1;
            Point point3 = points[i3];
            dArr[i2][c] = (point2.x - point.x) / 6.0d;
            dArr[i2][1] = (point3.x - point.x) / 3.0d;
            dArr[i2][2] = (point3.x - point2.x) / 6.0d;
            dArr2[i2] = ((point3.y - point2.y) / (point3.x - point2.x)) - ((point2.y - point.y) / (point2.x - point.x));
            i2 = i3;
            c = 0;
            d = 0.0d;
        }
        double d2 = d;
        dArr2[c] = d2;
        dArr2[i] = d2;
        double[] dArr4 = dArr[i];
        dArr4[1] = 1.0d;
        dArr4[c] = d2;
        dArr4[2] = d2;
        int i4 = 1;
        while (i4 < length) {
            double[] dArr5 = dArr[i4];
            double d3 = dArr5[c];
            int i5 = i4 - 1;
            double[] dArr6 = dArr[i5];
            double d4 = d3 / dArr6[1];
            dArr5[1] = dArr5[1] - (dArr6[2] * d4);
            dArr5[c] = 0.0d;
            dArr2[i4] = dArr2[i4] - (d4 * dArr2[i5]);
            i4++;
            c = 0;
        }
        for (int i6 = length - 2; i6 >= 0; i6--) {
            double[] dArr7 = dArr[i6];
            double d5 = dArr7[2];
            int i7 = i6 + 1;
            double[] dArr8 = dArr[i7];
            double d6 = d5 / dArr8[1];
            dArr7[1] = dArr7[1] - (dArr8[0] * d6);
            dArr7[2] = 0.0d;
            dArr2[i6] = dArr2[i6] - (d6 * dArr2[i7]);
        }
        ArrayList<Double> arrayList = new ArrayList<>(length);
        for (int i8 = 0; i8 < length; i8++) {
            arrayList.add(Double.valueOf(dArr2[i8] / dArr[i8][1]));
        }
        return arrayList;
    }
}
