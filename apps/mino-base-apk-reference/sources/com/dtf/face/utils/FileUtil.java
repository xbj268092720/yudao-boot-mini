package com.dtf.face.utils;

import android.content.Context;
import android.text.TextUtils;
import com.dtf.face.log.RecordService;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FileUtil {
    public static final String FILE_TAG = "dtf";

    public static List<String> deleteDir(File file) {
        List<String> arrayList = new ArrayList<>();
        if (file != null && file.exists() && file.isDirectory()) {
            try {
                arrayList = deleteDirChildren(file.getAbsolutePath());
                if (!file.delete()) {
                    arrayList.add(file.getAbsolutePath());
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public static void deleteDirChild(File file, String str, String str2) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null && file2.exists()) {
                if (str2 == null || !file2.getName().contains(str2)) {
                    if (!TextUtils.isEmpty(str) && str.equals(MiscUtil.getFileMd5(file2.getAbsolutePath())) && !deleteFile(file2)) {
                        RecordService.getInstance().recordEvent(2, "fileDeleteError", "msg", file.getAbsolutePath());
                    }
                } else if (!deleteFile(file2)) {
                    RecordService.getInstance().recordEvent(2, "fileDeleteError", "msg", file.getAbsolutePath());
                }
            }
        }
    }

    public static List<String> deleteDirChildren(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            return deleteDirChildren(new File(str));
        }
        arrayList.add(str);
        return arrayList;
    }

    public static void deleteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        deleteFile(new File(str));
    }

    public static byte[] fileToBytes(File file) {
        if (file != null && file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
        return null;
    }

    public static List<String> fileToList(File file) {
        Throwable th;
        BufferedReader bufferedReader;
        ArrayList arrayList = new ArrayList();
        if (file != null && file.exists()) {
            FileReader fileReader = null;
            try {
                try {
                    FileReader fileReader2 = new FileReader(file);
                    try {
                        bufferedReader = new BufferedReader(fileReader2);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                arrayList.add(line);
                            } catch (Exception unused) {
                                fileReader = fileReader2;
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return arrayList;
                            } catch (Throwable th2) {
                                th = th2;
                                fileReader = fileReader2;
                                if (fileReader != null) {
                                    try {
                                        fileReader.close();
                                    } catch (Exception unused2) {
                                        throw th;
                                    }
                                }
                                if (bufferedReader == null) {
                                    throw th;
                                }
                                bufferedReader.close();
                                throw th;
                            }
                        }
                        fileReader2.close();
                        bufferedReader.close();
                    } catch (Exception unused3) {
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                    }
                } catch (Exception unused4) {
                }
            } catch (Exception unused5) {
                bufferedReader = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        }
        return arrayList;
    }

    public static String getCachePath(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            return cacheDir.getAbsolutePath();
        }
        return null;
    }

    public static String getFilePath(Context context) {
        File filesDir;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return null;
        }
        return filesDir.getAbsolutePath();
    }

    public static long getFileSize(File file) {
        if (file != null && file.exists() && file.isFile()) {
            return file.length();
        }
        return 0L;
    }

    public static void mkDir(File file) {
        if (file == null || file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static void writeContentToFile(File file, String str) throws IOException {
        Throwable th;
        FileWriter fileWriter;
        deleteFile(file);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                file.createNewFile();
                fileWriter = new FileWriter(file);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.write(str);
                        bufferedWriter2.flush();
                        bufferedWriter2.close();
                        fileWriter.close();
                        bufferedWriter2.close();
                        fileWriter.close();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        try {
                            RecordService.getInstance().recordException(th);
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                            if (fileWriter != null) {
                                fileWriter.close();
                            }
                        } catch (Throwable th3) {
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (Exception unused) {
                                    throw th3;
                                }
                            }
                            if (fileWriter != null) {
                                fileWriter.close();
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th5) {
            th = th5;
            fileWriter = null;
        }
    }

    public static void writeLine(File file, String str) {
        Throwable th;
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        if (file == null) {
            return;
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException unused) {
            }
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file, true);
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.newLine();
                    bufferedWriter.close();
                    fileWriter.close();
                } catch (Exception unused3) {
                    bufferedWriter2 = bufferedWriter;
                    if (bufferedWriter2 != null) {
                        bufferedWriter2.close();
                    }
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter2 = bufferedWriter;
                    if (bufferedWriter2 != null) {
                        try {
                            bufferedWriter2.close();
                        } catch (Exception unused4) {
                            throw th;
                        }
                    }
                    if (fileWriter == null) {
                        throw th;
                    }
                    fileWriter.close();
                    throw th;
                }
            } catch (Exception unused5) {
            }
        } catch (Exception unused6) {
            fileWriter = null;
        } catch (Throwable th4) {
            th = th4;
            fileWriter = null;
        }
    }

    public static boolean deleteFile(File file) {
        if (file == null || !file.exists() || !file.isFile()) {
            return false;
        }
        try {
            return file.delete();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static List<String> deleteDirChildren(File file) {
        return deleteDirChildren(file, null);
    }

    public static List<String> deleteDirChildren(File file, List<String> list) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        if (file != null && file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.exists()) {
                    if (file2.isFile() && (list == null || !list.contains(file2.getName()))) {
                        if (!deleteFile(file2)) {
                            arrayList.add(file2.getAbsolutePath());
                        }
                    } else if (file2.isDirectory()) {
                        List<String> listDeleteDir = deleteDir(file2);
                        if (listDeleteDir.size() > 0) {
                            arrayList.addAll(listDeleteDir);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
