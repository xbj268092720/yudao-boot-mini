package io.rong.common.dlog;

import io.rong.common.rlog.RLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes2.dex */
public class LogZipper {
    /* JADX WARN: Removed duplicated region for block: B:61:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean gzipFile(String sourceFile, String targetFile) throws Throwable {
        FileInputStream fileInputStream;
        GZIPOutputStream gZIPOutputStream = null;
        try {
            File file = new File(sourceFile);
            if (file.exists() && file.length() != 0) {
                byte[] bArr = new byte[1024];
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(targetFile));
                try {
                    fileInputStream = new FileInputStream(file);
                    while (true) {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            gZIPOutputStream2.write(bArr, 0, i);
                        } catch (Exception e) {
                            e = e;
                            gZIPOutputStream = gZIPOutputStream2;
                            try {
                                e.printStackTrace();
                                if (gZIPOutputStream != null) {
                                    try {
                                        gZIPOutputStream.close();
                                    } catch (IOException unused) {
                                        RLog.e("LogZipper", "gzipFile gzStream close error");
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused2) {
                                        RLog.e("LogZipper", "gzipFile in close error");
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                if (gZIPOutputStream != null) {
                                    try {
                                        gZIPOutputStream.close();
                                    } catch (IOException unused3) {
                                        RLog.e("LogZipper", "gzipFile gzStream close error");
                                    }
                                }
                                if (fileInputStream == null) {
                                    try {
                                        fileInputStream.close();
                                        throw th;
                                    } catch (IOException unused4) {
                                        RLog.e("LogZipper", "gzipFile in close error");
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                            }
                            if (fileInputStream == null) {
                            }
                        }
                    }
                    gZIPOutputStream2.finish();
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException unused5) {
                        RLog.e("LogZipper", "gzipFile gzStream close error");
                    }
                    try {
                        fileInputStream.close();
                        return true;
                    } catch (IOException unused6) {
                        RLog.e("LogZipper", "gzipFile in close error");
                        return true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            }
            return false;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }
}
