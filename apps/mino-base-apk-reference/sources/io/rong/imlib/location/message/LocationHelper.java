package io.rong.imlib.location.message;

/* loaded from: classes.dex */
public class LocationHelper {
    private static final String TAG = "LocationHelper";
    static double a = 6378245.0d;
    static double ee = 0.006693421622965943d;
    static double pi = 3.141592653589793d;

    static double transformLat(double x, double y) {
        double d = x * 2.0d;
        return (-100.0d) + d + (y * 3.0d) + (y * 0.2d * y) + (0.1d * x * y) + (Math.sqrt(Math.abs(x)) * 0.2d) + ((((Math.sin((x * 6.0d) * pi) * 20.0d) + (Math.sin(d * pi) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(pi * y) * 20.0d) + (Math.sin((y / 3.0d) * pi) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((y / 12.0d) * pi) * 160.0d) + (Math.sin((y * pi) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    static double transformLon(double x, double y) {
        double d = x * 0.1d;
        return x + 300.0d + (y * 2.0d) + (d * x) + (d * y) + (Math.sqrt(Math.abs(x)) * 0.1d) + ((((Math.sin((6.0d * x) * pi) * 20.0d) + (Math.sin((x * 2.0d) * pi) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(pi * x) * 20.0d) + (Math.sin((x / 3.0d) * pi) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((x / 12.0d) * pi) * 150.0d) + (Math.sin((x / 30.0d) * pi) * 300.0d)) * 2.0d) / 3.0d);
    }

    static Coordinate transform(double lat, double lon) {
        double d = lon - 105.0d;
        double d2 = lat - 35.0d;
        double dTransformLat = transformLat(d, d2);
        double dTransformLon = transformLon(d, d2);
        double d3 = (lat / 180.0d) * pi;
        double dSin = Math.sin(d3);
        double d4 = 1.0d - ((ee * dSin) * dSin);
        double dSqrt = Math.sqrt(d4);
        double d5 = a;
        return new Coordinate(lat + ((dTransformLat * 180.0d) / ((((1.0d - ee) * d5) / (d4 * dSqrt)) * pi)), lon + ((dTransformLon * 180.0d) / (((d5 / dSqrt) * Math.cos(d3)) * pi)));
    }

    static Coordinate wgs84ToGcj02(double lat, double lon) {
        return transform(lat, lon);
    }

    public static Coordinate gcj02ToWgs84(double lat, double lon) {
        Coordinate coordinateTransform = transform(lat, lon);
        return new Coordinate((lat * 2.0d) - coordinateTransform.lat, (lon * 2.0d) - coordinateTransform.lon);
    }

    static Coordinate gcj02ToWgs84Exact(double lat, double lon) {
        double d;
        double d2;
        double d3 = lat - 0.01d;
        double d4 = lon - 0.01d;
        double d5 = lat + 0.01d;
        double d6 = lon + 0.01d;
        int i = 0;
        do {
            d = (d3 + d5) / 2.0d;
            d2 = (d4 + d6) / 2.0d;
            Coordinate coordinateWgs84ToGcj02 = wgs84ToGcj02(d, d2);
            double d7 = coordinateWgs84ToGcj02.lat - lat;
            double d8 = coordinateWgs84ToGcj02.lon - lon;
            if (Math.abs(d7) < 1.0E-6d && Math.abs(d8) < 1.0E-6d) {
                break;
            }
            if (d7 > 0.0d) {
                d5 = d;
            } else {
                d3 = d;
            }
            if (d8 > 0.0d) {
                d6 = d2;
            } else {
                d4 = d2;
            }
            i++;
        } while (i <= 100);
        return new Coordinate(d, d2);
    }

    static class Coordinate {
        private final double lat;
        private final double lon;

        public Coordinate(double lat, double lon) {
            this.lat = lat;
            this.lon = lon;
        }

        public double getLat() {
            return this.lat;
        }

        public double getLon() {
            return this.lon;
        }
    }
}
