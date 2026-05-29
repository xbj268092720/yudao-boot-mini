package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* compiled from: com.android.billingclient:billing@@6.2.1 */
/* loaded from: classes2.dex */
final class zzen<T> implements zzev<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzfw.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzek zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzdy zzl;
    private final zzfm zzm;
    private final zzcq zzn;
    private final zzep zzo;
    private final zzef zzp;

    private zzen(int[] iArr, Object[] objArr, int i, int i2, zzek zzekVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzep zzepVar, zzdy zzdyVar, zzfm zzfmVar, zzcq zzcqVar, zzef zzefVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzcqVar != null && zzcqVar.zzc(zzekVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i4;
        this.zzk = i5;
        this.zzo = zzepVar;
        this.zzl = zzdyVar;
        this.zzm = zzfmVar;
        this.zzn = zzcqVar;
        this.zzg = zzekVar;
        this.zzp = zzefVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzI(obj2, i)) {
            int iZzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzev zzevVarZzv = zzv(i);
            if (!zzI(obj, i)) {
                if (zzL(object)) {
                    Object objZze = zzevVarZzv.zze();
                    zzevVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzevVarZzv.zze();
                zzevVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzevVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzM(obj2, i2, i)) {
            int iZzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzev zzevVarZzv = zzv(i);
            if (!zzM(obj, i2, i)) {
                if (zzL(object)) {
                    Object objZze = zzevVarZzv.zze();
                    zzevVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzevVarZzv.zze();
                zzevVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzevVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i) {
        int iZzp = zzp(i);
        long j = 1048575 & iZzp;
        if (j == 1048575) {
            return;
        }
        zzfw.zzq(obj, j, (1 << (iZzp >>> 20)) | zzfw.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzfw.zzq(obj, zzp(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzs(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzI(obj, i) == zzI(obj2, i);
    }

    private final boolean zzI(Object obj, int i) {
        int iZzp = zzp(i);
        long j = iZzp & 1048575;
        if (j != 1048575) {
            return (zzfw.zzc(obj, j) & (1 << (iZzp >>> 20))) != 0;
        }
        int iZzs = zzs(i);
        long j2 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzfw.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzfw.zzb(obj, j2)) != 0;
            case 2:
                return zzfw.zzd(obj, j2) != 0;
            case 3:
                return zzfw.zzd(obj, j2) != 0;
            case 4:
                return zzfw.zzc(obj, j2) != 0;
            case 5:
                return zzfw.zzd(obj, j2) != 0;
            case 6:
                return zzfw.zzc(obj, j2) != 0;
            case 7:
                return zzfw.zzw(obj, j2);
            case 8:
                Object objZzf = zzfw.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzcc) {
                    return !zzcc.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzfw.zzf(obj, j2) != null;
            case 10:
                return !zzcc.zzb.equals(zzfw.zzf(obj, j2));
            case 11:
                return zzfw.zzc(obj, j2) != 0;
            case 12:
                return zzfw.zzc(obj, j2) != 0;
            case 13:
                return zzfw.zzc(obj, j2) != 0;
            case 14:
                return zzfw.zzd(obj, j2) != 0;
            case 15:
                return zzfw.zzc(obj, j2) != 0;
            case 16:
                return zzfw.zzd(obj, j2) != 0;
            case 17:
                return zzfw.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzI(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzK(Object obj, int i, zzev zzevVar) {
        return zzevVar.zzk(zzfw.zzf(obj, i & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzdd) {
            return ((zzdd) obj).zzx();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzfw.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzfw.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i, Object obj, zzge zzgeVar) throws IOException {
        if (obj instanceof String) {
            zzgeVar.zzF(i, (String) obj);
        } else {
            zzgeVar.zzd(i, (zzcc) obj);
        }
    }

    static zzfn zzd(Object obj) {
        zzdd zzddVar = (zzdd) obj;
        zzfn zzfnVar = zzddVar.zzc;
        if (zzfnVar != zzfn.zzc()) {
            return zzfnVar;
        }
        zzfn zzfnVarZzf = zzfn.zzf();
        zzddVar.zzc = zzfnVarZzf;
        return zzfnVarZzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzen zzl(Class cls, zzeh zzehVar, zzep zzepVar, zzdy zzdyVar, zzfm zzfmVar, zzcq zzcqVar, zzef zzefVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        zzeu zzeuVar;
        int iObjectFieldOffset;
        String str;
        int i19;
        int i20;
        int iObjectFieldOffset2;
        Field fieldZzz;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldZzz2;
        Object obj2;
        Field fieldZzz3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        if (!(zzehVar instanceof zzeu)) {
            throw null;
        }
        zzeu zzeuVar2 = (zzeu) zzehVar;
        String strZzd = zzeuVar2.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (strZzd.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i30 = iCharAt3 & 8191;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt13 = strZzd.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt3 = i30 | (cCharAt13 << i31);
            i29 = i27;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i5 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt4 = strZzd.charAt(i29);
            if (iCharAt4 >= 55296) {
                int i33 = iCharAt4 & 8191;
                int i34 = 13;
                while (true) {
                    i14 = i32 + 1;
                    cCharAt8 = strZzd.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i14;
                }
                iCharAt4 = i33 | (cCharAt8 << i34);
                i32 = i14;
            }
            int i35 = i32 + 1;
            int iCharAt5 = strZzd.charAt(i32);
            if (iCharAt5 >= 55296) {
                int i36 = iCharAt5 & 8191;
                int i37 = 13;
                while (true) {
                    i13 = i35 + 1;
                    cCharAt7 = strZzd.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i13;
                }
                iCharAt5 = i36 | (cCharAt7 << i37);
                i35 = i13;
            }
            int i38 = i35 + 1;
            int iCharAt6 = strZzd.charAt(i35);
            if (iCharAt6 >= 55296) {
                int i39 = iCharAt6 & 8191;
                int i40 = 13;
                while (true) {
                    i12 = i38 + 1;
                    cCharAt6 = strZzd.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i12;
                }
                iCharAt6 = i39 | (cCharAt6 << i40);
                i38 = i12;
            }
            int i41 = i38 + 1;
            int iCharAt7 = strZzd.charAt(i38);
            if (iCharAt7 >= 55296) {
                int i42 = iCharAt7 & 8191;
                int i43 = 13;
                while (true) {
                    i11 = i41 + 1;
                    cCharAt5 = strZzd.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i11;
                }
                iCharAt7 = i42 | (cCharAt5 << i43);
                i41 = i11;
            }
            int i44 = i41 + 1;
            iCharAt = strZzd.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & 8191;
                int i46 = 13;
                while (true) {
                    i10 = i44 + 1;
                    cCharAt4 = strZzd.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i10;
                }
                iCharAt = i45 | (cCharAt4 << i46);
                i44 = i10;
            }
            int i47 = i44 + 1;
            iCharAt2 = strZzd.charAt(i44);
            if (iCharAt2 >= 55296) {
                int i48 = iCharAt2 & 8191;
                int i49 = 13;
                while (true) {
                    i9 = i47 + 1;
                    cCharAt3 = strZzd.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i9;
                }
                iCharAt2 = i48 | (cCharAt3 << i49);
                i47 = i9;
            }
            int i50 = i47 + 1;
            int iCharAt8 = strZzd.charAt(i47);
            if (iCharAt8 >= 55296) {
                int i51 = iCharAt8 & 8191;
                int i52 = 13;
                while (true) {
                    i8 = i50 + 1;
                    cCharAt2 = strZzd.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i8;
                }
                iCharAt8 = i51 | (cCharAt2 << i52);
                i50 = i8;
            }
            int i53 = i50 + 1;
            int iCharAt9 = strZzd.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i7 = i53 + 1;
                    cCharAt = strZzd.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i7;
                }
                iCharAt9 = i54 | (cCharAt << i55);
                i53 = i7;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i3 = iCharAt6;
            i4 = iCharAt9;
            i5 = iCharAt4;
            i6 = iCharAt7;
            i29 = i53;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzeuVar2.zze();
        Class<?> cls2 = zzeuVar2.zza().getClass();
        int i56 = i4 + iCharAt2;
        int i57 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i57];
        int i58 = 0;
        int i59 = 0;
        int i60 = i4;
        int i61 = i56;
        while (i29 < length) {
            int i62 = i29 + 1;
            int iCharAt10 = strZzd.charAt(i29);
            if (iCharAt10 >= c) {
                int i63 = iCharAt10 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i26 = i64 + 1;
                    cCharAt12 = strZzd.charAt(i64);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i63 |= (cCharAt12 & 8191) << i65;
                    i65 += 13;
                    i64 = i26;
                }
                iCharAt10 = i63 | (cCharAt12 << i65);
                i15 = i26;
            } else {
                i15 = i62;
            }
            int i66 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i67 = iCharAt11 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i25 = i68 + 1;
                    cCharAt11 = strZzd.charAt(i68);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i67 |= (cCharAt11 & 8191) << i69;
                    i69 += 13;
                    i68 = i25;
                }
                iCharAt11 = i67 | (cCharAt11 << i69);
                i16 = i25;
            } else {
                i16 = i66;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i58] = i59;
                i58++;
            }
            int i70 = iCharAt11 & 255;
            int i71 = iCharAt11 & 2048;
            int i72 = length;
            if (i70 >= 51) {
                int i73 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i74 = 13;
                    int i75 = iCharAt12 & 8191;
                    int i76 = i73;
                    while (true) {
                        i24 = i76 + 1;
                        cCharAt10 = strZzd.charAt(i76);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i74;
                        i74 += 13;
                        i76 = i24;
                        c2 = 55296;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i74);
                    i22 = i24;
                } else {
                    i22 = i73;
                }
                int i77 = i22;
                int i78 = i70 - 51;
                i18 = i6;
                if (i78 == 9 || i78 == 17) {
                    i23 = i2 + 1;
                    int i79 = i59 / 3;
                    objArr[i79 + i79 + 1] = objArrZze[i2];
                } else {
                    if (i78 == 12) {
                        if (zzeuVar2.zzc() == 1 || i71 != 0) {
                            i23 = i2 + 1;
                            int i80 = i59 / 3;
                            objArr[i80 + i80 + 1] = objArrZze[i2];
                        } else {
                            i71 = 0;
                        }
                    }
                    int i81 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i81];
                    if (obj instanceof Field) {
                        fieldZzz2 = zzz(cls2, (String) obj);
                        objArrZze[i81] = fieldZzz2;
                    } else {
                        fieldZzz2 = (Field) obj;
                    }
                    i17 = i3;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz2);
                    int i82 = i81 + 1;
                    obj2 = objArrZze[i82];
                    if (obj2 instanceof Field) {
                        fieldZzz3 = zzz(cls2, (String) obj2);
                        objArrZze[i82] = fieldZzz3;
                    } else {
                        fieldZzz3 = (Field) obj2;
                    }
                    str = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz3);
                    i19 = i77;
                    i20 = 0;
                    zzeuVar = zzeuVar2;
                }
                i2 = i23;
                int i812 = iCharAt12 + iCharAt12;
                obj = objArrZze[i812];
                if (obj instanceof Field) {
                }
                i17 = i3;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz2);
                int i822 = i812 + 1;
                obj2 = objArrZze[i822];
                if (obj2 instanceof Field) {
                }
                str = strZzd;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz3);
                i19 = i77;
                i20 = 0;
                zzeuVar = zzeuVar2;
            } else {
                i17 = i3;
                i18 = i6;
                int i83 = i2 + 1;
                Field fieldZzz4 = zzz(cls2, (String) objArrZze[i2]);
                if (i70 == 9 || i70 == 17) {
                    zzeuVar = zzeuVar2;
                    int i84 = i59 / 3;
                    objArr[i84 + i84 + 1] = fieldZzz4.getType();
                } else {
                    if (i70 == 27) {
                        zzeuVar = zzeuVar2;
                        i21 = i83 + 1;
                    } else if (i70 == 49) {
                        i21 = i83 + 1;
                        zzeuVar = zzeuVar2;
                    } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                        zzeuVar = zzeuVar2;
                        if (zzeuVar2.zzc() == 1 || i71 != 0) {
                            i21 = i83 + 1;
                            int i85 = i59 / 3;
                            objArr[i85 + i85 + 1] = objArrZze[i83];
                            i83 = i21;
                        } else {
                            i71 = 0;
                        }
                    } else {
                        if (i70 == 50) {
                            int i86 = i83 + 1;
                            int i87 = i60 + 1;
                            iArr[i60] = i59;
                            int i88 = i59 / 3;
                            int i89 = i88 + i88;
                            objArr[i89] = objArrZze[i83];
                            if (i71 != 0) {
                                i83 = i86 + 1;
                                objArr[i89 + 1] = objArrZze[i86];
                                i60 = i87;
                            } else {
                                i83 = i86;
                                i60 = i87;
                                i71 = 0;
                            }
                        }
                        zzeuVar = zzeuVar2;
                    }
                    int i90 = i59 / 3;
                    objArr[i90 + i90 + 1] = objArrZze[i83];
                    i83 = i21;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzz4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i70 > 17) {
                    str = strZzd;
                    i19 = i16;
                    i20 = 0;
                } else {
                    int i91 = i16 + 1;
                    int iCharAt13 = strZzd.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i92 = iCharAt13 & 8191;
                        int i93 = 13;
                        while (true) {
                            i19 = i91 + 1;
                            cCharAt9 = strZzd.charAt(i91);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i92 |= (cCharAt9 & 8191) << i93;
                            i93 += 13;
                            i91 = i19;
                        }
                        iCharAt13 = i92 | (cCharAt9 << i93);
                    } else {
                        i19 = i91;
                    }
                    int i94 = i5 + i5 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i94];
                    str = strZzd;
                    if (obj3 instanceof Field) {
                        fieldZzz = (Field) obj3;
                    } else {
                        fieldZzz = zzz(cls2, (String) obj3);
                        objArrZze[i94] = fieldZzz;
                    }
                    i20 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz);
                }
                if (i70 >= 18 && i70 <= 49) {
                    iArr[i61] = iObjectFieldOffset3;
                    i61++;
                }
                i2 = i83;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i95 = i59 + 1;
            iArr2[i59] = iCharAt10;
            int i96 = i95 + 1;
            iArr2[i95] = iObjectFieldOffset2 | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i71 != 0 ? Integer.MIN_VALUE : 0) | (i70 << 20);
            i59 = i96 + 1;
            iArr2[i96] = (i20 << 20) | iObjectFieldOffset;
            i29 = i19;
            length = i72;
            zzeuVar2 = zzeuVar;
            strZzd = str;
            i6 = i18;
            i3 = i17;
            c = 55296;
        }
        zzeu zzeuVar3 = zzeuVar2;
        return new zzen(iArr2, objArr, i3, i6, zzeuVar3.zza(), zzeuVar3.zzc(), false, iArr, i4, i56, zzepVar, zzdyVar, zzfmVar, zzcqVar, zzefVar);
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzfw.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzfw.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzfw.zzf(obj, j)).intValue();
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzs(int i) {
        return this.zzc[i + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzfw.zzf(obj, j)).longValue();
    }

    private final zzdh zzu(int i) {
        int i2 = i / 3;
        return (zzdh) this.zzd[i2 + i2 + 1];
    }

    private final zzev zzv(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzev zzevVar = (zzev) objArr[i3];
        if (zzevVar != null) {
            return zzevVar;
        }
        zzev zzevVarZzb = zzes.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzevVarZzb;
        return zzevVarZzb;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzev zzevVarZzv = zzv(i);
        int iZzs = zzs(i) & 1048575;
        if (!zzI(obj, i)) {
            return zzevVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzevVarZzv.zze();
        if (object != null) {
            zzevVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzev zzevVarZzv = zzv(i2);
        if (!zzM(obj, i, i2)) {
            return zzevVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i2) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzevVarZzv.zze();
        if (object != null) {
            zzevVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x054d  */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v109, types: [com.google.android.gms.internal.play_billing.zzds] */
    /* JADX WARN: Type inference failed for: r0v111, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v113, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v130 */
    /* JADX WARN: Type inference failed for: r0v178, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v248, types: [int] */
    /* JADX WARN: Type inference failed for: r0v255, types: [int] */
    /* JADX WARN: Type inference failed for: r0v260 */
    /* JADX WARN: Type inference failed for: r0v261 */
    /* JADX WARN: Type inference failed for: r0v262 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v112, types: [int] */
    /* JADX WARN: Type inference failed for: r1v115, types: [int] */
    /* JADX WARN: Type inference failed for: r1v154 */
    /* JADX WARN: Type inference failed for: r1v157 */
    /* JADX WARN: Type inference failed for: r1v158 */
    /* JADX WARN: Type inference failed for: r1v159 */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v72, types: [int] */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r2v26, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49, types: [int] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v35, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v42, types: [int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.play_billing.zzev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(Object obj) {
        int i;
        int i2;
        ?? r5;
        int iZzw;
        int iZzw2;
        int iZzw3;
        int iZzx;
        int iZzw4;
        int iZzw5;
        int iZzd;
        int iZzw6;
        int size;
        int iZzw7;
        ?? Zzg;
        int iZzv;
        int iZzv2;
        ?? Zzw;
        int iZzu;
        ?? Zzw2;
        ?? Zzw3;
        int iZze;
        int iZzw8;
        int iZzw9;
        ?? r4;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i3 = 1048575;
        ?? r1 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.zzc.length) {
            int iZzs = zzs(i4);
            int iZzr = zzr(iZzs);
            int[] iArr = this.zzc;
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & i3;
            if (iZzr <= 17) {
                if (i9 != i6) {
                    r1 = i9 == i3 ? z : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i = i6;
                i2 = r1;
                r5 = 1 << (i8 >>> 20);
            } else {
                i = i6;
                i2 = r1;
                r5 = z;
            }
            int i10 = iZzs & i3;
            if (iZzr >= zzcv.DOUBLE_LIST_PACKED.zza()) {
                zzcv.SINT64_LIST_PACKED.zza();
            }
            long j = i10;
            switch (iZzr) {
                case 0:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw + 8;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 1:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw2 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw2 + 4;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 2:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(j2);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 3:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(j3);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 4:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(j4);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 5:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw + 8;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 6:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw2 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw2 + 4;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 7:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw4 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw4 + 1;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 8:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzcc) {
                            iZzw5 = zzck.zzw(i11);
                            iZzd = ((zzcc) object).zzd();
                            iZzw6 = zzck.zzw(iZzd);
                            Zzw3 = iZzw5 + iZzw6 + iZzd;
                            i5 += Zzw3;
                            i4 += 3;
                            i6 = i;
                            r1 = i2;
                            z = false;
                            i3 = 1048575;
                        } else {
                            iZzw3 = zzck.zzw(i11);
                            iZzx = zzck.zzv((String) object);
                            Zzw3 = iZzw3 + iZzx;
                            i5 += Zzw3;
                            i4 += 3;
                            i6 = i;
                            r1 = i2;
                            z = false;
                            i3 = 1048575;
                        }
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 9:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        Zzw3 = zzex.zzh(i7, unsafe.getObject(obj, j), zzv(i4));
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 10:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        zzcc zzccVar = (zzcc) unsafe.getObject(obj, j);
                        iZzw5 = zzck.zzw(i7 << 3);
                        iZzd = zzccVar.zzd();
                        iZzw6 = zzck.zzw(iZzd);
                        Zzw3 = iZzw5 + iZzw6 + iZzd;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 11:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzw(i12);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 12:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(j5);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 13:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw2 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw2 + 4;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 14:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        iZzw = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw + 8;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 15:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzw((i13 >> 31) ^ (i13 + i13));
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 16:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx((j6 >> 63) ^ (j6 + j6));
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 17:
                    if (zzJ(obj, i4, i, i2, r5)) {
                        Zzw3 = zzck.zzt(i7, (zzek) unsafe.getObject(obj, j), zzv(i4));
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 18:
                    Zzw3 = zzex.zzd(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 19:
                    Zzw3 = zzex.zzb(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzex.zza;
                    Zzg = list.size() == 0 ? z : zzex.zzg(list) + (list.size() * zzck.zzw(i7 << 3));
                    i5 += Zzg;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zzex.zza;
                    size = list2.size();
                    if (size != 0) {
                        iZzw3 = zzex.zzl(list2);
                        iZzw7 = zzck.zzw(i7 << 3);
                        iZzx = size * iZzw7;
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzex.zza;
                    size = list3.size();
                    if (size != 0) {
                        iZzw3 = zzex.zzf(list3);
                        iZzw7 = zzck.zzw(i7 << 3);
                        iZzx = size * iZzw7;
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 23:
                    Zzw3 = zzex.zzd(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 24:
                    Zzw3 = zzex.zzb(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zzex.zza;
                    int size2 = list4.size();
                    Zzw3 = size2 == 0 ? z : size2 * (zzck.zzw(i7 << 3) + 1);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zzex.zza;
                    int size3 = r0.size();
                    if (size3 != 0) {
                        int iZzw10 = zzck.zzw(i7 << 3) * size3;
                        if (r0 instanceof zzds) {
                            ?? r02 = (zzds) r0;
                            Zzg = iZzw10;
                            for (?? r3 = z; r3 < size3; r3++) {
                                Object objZzf = r02.zzf(r3);
                                if (objZzf instanceof zzcc) {
                                    int iZzd2 = ((zzcc) objZzf).zzd();
                                    iZzv2 = Zzg + zzck.zzw(iZzd2) + iZzd2;
                                } else {
                                    iZzv2 = Zzg + zzck.zzv((String) objZzf);
                                }
                                Zzg = iZzv2;
                            }
                        } else {
                            Zzg = iZzw10;
                            for (?? r32 = z; r32 < size3; r32++) {
                                Object obj2 = r0.get(r32);
                                if (obj2 instanceof zzcc) {
                                    int iZzd3 = ((zzcc) obj2).zzd();
                                    iZzv = Zzg + zzck.zzw(iZzd3) + iZzd3;
                                } else {
                                    iZzv = Zzg + zzck.zzv((String) obj2);
                                }
                                Zzg = iZzv;
                            }
                        }
                    }
                    i5 += Zzg;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                    break;
                case 27:
                    ?? r03 = (List) unsafe.getObject(obj, j);
                    zzev zzevVarZzv = zzv(i4);
                    int i19 = zzex.zza;
                    int size4 = r03.size();
                    if (size4 == 0) {
                        Zzw = z;
                    } else {
                        Zzw = zzck.zzw(i7 << 3) * size4;
                        for (?? r42 = z; r42 < size4; r42++) {
                            Object obj3 = r03.get(r42);
                            if (obj3 instanceof zzdq) {
                                int iZza = ((zzdq) obj3).zza();
                                iZzu = (Zzw == true ? 1 : 0) + zzck.zzw(iZza) + iZza;
                            } else {
                                iZzu = (Zzw == true ? 1 : 0) + zzck.zzu((zzek) obj3, zzevVarZzv);
                            }
                            Zzw = iZzu;
                        }
                    }
                    i5 += Zzw;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 28:
                    ?? r04 = (List) unsafe.getObject(obj, j);
                    int i20 = zzex.zza;
                    int size5 = r04.size();
                    if (size5 == 0) {
                        Zzw2 = z;
                    } else {
                        Zzw2 = size5 * zzck.zzw(i7 << 3);
                        for (?? r2 = z; r2 < r04.size(); r2++) {
                            int iZzd4 = ((zzcc) r04.get(r2)).zzd();
                            Zzw2 += zzck.zzw(iZzd4) + iZzd4;
                        }
                    }
                    i5 += Zzw2;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zzex.zza;
                    size = list5.size();
                    if (size != 0) {
                        iZzw3 = zzex.zzk(list5);
                        iZzw7 = zzck.zzw(i7 << 3);
                        iZzx = size * iZzw7;
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zzex.zza;
                    size = list6.size();
                    if (size != 0) {
                        iZzw3 = zzex.zza(list6);
                        iZzw7 = zzck.zzw(i7 << 3);
                        iZzx = size * iZzw7;
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 31:
                    Zzw3 = zzex.zzb(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 32:
                    Zzw3 = zzex.zzd(i7, (List) unsafe.getObject(obj, j), z);
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zzex.zza;
                    size = list7.size();
                    if (size != 0) {
                        iZzw3 = zzex.zzi(list7);
                        iZzw7 = zzck.zzw(i7 << 3);
                        iZzx = size * iZzw7;
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzex.zza;
                    size = list8.size();
                    if (size != 0) {
                        iZzw3 = zzex.zzj(list8);
                        iZzw7 = zzck.zzw(i7 << 3);
                        iZzx = size * iZzw7;
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                    i5 += Zzw3;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 35:
                    iZze = zzex.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 36:
                    iZze = zzex.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 37:
                    iZze = zzex.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 38:
                    iZze = zzex.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 39:
                    iZze = zzex.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 40:
                    iZze = zzex.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 41:
                    iZze = zzex.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzex.zza;
                    iZze = list9.size();
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 43:
                    iZze = zzex.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 44:
                    iZze = zzex.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 45:
                    iZze = zzex.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 46:
                    iZze = zzex.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 47:
                    iZze = zzex.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 48:
                    iZze = zzex.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzw8 = zzck.zzw(i7 << 3);
                        iZzw9 = zzck.zzw(iZze);
                        Zzw2 = iZzw8 + iZzw9 + iZze;
                        i5 += Zzw2;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 49:
                    ?? r05 = (List) unsafe.getObject(obj, j);
                    zzev zzevVarZzv2 = zzv(i4);
                    int i26 = zzex.zza;
                    int size6 = r05.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        ?? r33 = z2;
                        while (r33 < size6) {
                            int iZzt = zzck.zzt(i7, (zzek) r05.get(r33), zzevVarZzv2);
                            r33++;
                            r4 = (r4 == true ? 1 : 0) + iZzt;
                        }
                    }
                    i5 += r4;
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 50:
                    zzee zzeeVar = (zzee) unsafe.getObject(obj, j);
                    if (zzeeVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzeeVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
                case 51:
                    if (zzM(obj, i7, i4)) {
                        iZzw = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw + 8;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 52:
                    if (zzM(obj, i7, i4)) {
                        iZzw2 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw2 + 4;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 53:
                    if (zzM(obj, i7, i4)) {
                        long jZzt = zzt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(jZzt);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 54:
                    if (zzM(obj, i7, i4)) {
                        long jZzt2 = zzt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(jZzt2);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 55:
                    if (zzM(obj, i7, i4)) {
                        long jZzo = zzo(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(jZzo);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 56:
                    if (zzM(obj, i7, i4)) {
                        iZzw = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw + 8;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 57:
                    if (zzM(obj, i7, i4)) {
                        iZzw2 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw2 + 4;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 58:
                    if (zzM(obj, i7, i4)) {
                        iZzw4 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw4 + 1;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 59:
                    if (zzM(obj, i7, i4)) {
                        int i27 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzcc) {
                            iZzw5 = zzck.zzw(i27);
                            iZzd = ((zzcc) object2).zzd();
                            iZzw6 = zzck.zzw(iZzd);
                            Zzw3 = iZzw5 + iZzw6 + iZzd;
                            i5 += Zzw3;
                            i4 += 3;
                            i6 = i;
                            r1 = i2;
                            z = false;
                            i3 = 1048575;
                        } else {
                            iZzw3 = zzck.zzw(i27);
                            iZzx = zzck.zzv((String) object2);
                            Zzw3 = iZzw3 + iZzx;
                            i5 += Zzw3;
                            i4 += 3;
                            i6 = i;
                            r1 = i2;
                            z = false;
                            i3 = 1048575;
                        }
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 60:
                    if (zzM(obj, i7, i4)) {
                        Zzw3 = zzex.zzh(i7, unsafe.getObject(obj, j), zzv(i4));
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 61:
                    if (zzM(obj, i7, i4)) {
                        zzcc zzccVar2 = (zzcc) unsafe.getObject(obj, j);
                        iZzw5 = zzck.zzw(i7 << 3);
                        iZzd = zzccVar2.zzd();
                        iZzw6 = zzck.zzw(iZzd);
                        Zzw3 = iZzw5 + iZzw6 + iZzd;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 62:
                    if (zzM(obj, i7, i4)) {
                        int iZzo = zzo(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzw(iZzo);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 63:
                    if (zzM(obj, i7, i4)) {
                        long jZzo2 = zzo(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx(jZzo2);
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 64:
                    if (zzM(obj, i7, i4)) {
                        iZzw2 = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw2 + 4;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 65:
                    if (zzM(obj, i7, i4)) {
                        iZzw = zzck.zzw(i7 << 3);
                        Zzw3 = iZzw + 8;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 66:
                    if (zzM(obj, i7, i4)) {
                        int iZzo2 = zzo(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzw((iZzo2 >> 31) ^ (iZzo2 + iZzo2));
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 67:
                    if (zzM(obj, i7, i4)) {
                        long jZzt3 = zzt(obj, j);
                        iZzw3 = zzck.zzw(i7 << 3);
                        iZzx = zzck.zzx((jZzt3 >> 63) ^ (jZzt3 + jZzt3));
                        Zzw3 = iZzw3 + iZzx;
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                case 68:
                    if (zzM(obj, i7, i4)) {
                        Zzw3 = zzck.zzt(i7, (zzek) unsafe.getObject(obj, j), zzv(i4));
                        i5 += Zzw3;
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    } else {
                        i4 += 3;
                        i6 = i;
                        r1 = i2;
                        z = false;
                        i3 = 1048575;
                    }
                default:
                    i4 += 3;
                    i6 = i;
                    r1 = i2;
                    z = false;
                    i3 = 1048575;
            }
        }
        zzfm zzfmVar = this.zzm;
        int iZza2 = i5 + zzfmVar.zza(zzfmVar.zzd(obj));
        if (!this.zzh) {
            return iZza2;
        }
        this.zzn.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzs = zzs(i4);
            int[] iArr = this.zzc;
            int i5 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iZzr) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzfw.zza(obj, j));
                    byte[] bArr = zzdl.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzfw.zzb(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zzfw.zzd(obj, j);
                    byte[] bArr2 = zzdl.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zzfw.zzd(obj, j);
                    byte[] bArr3 = zzdl.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zzfw.zzd(obj, j);
                    byte[] bArr4 = zzdl.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = zzdl.zza(zzfw.zzw(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) zzfw.zzf(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objZzf = zzfw.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zzfw.zzd(obj, j);
                    byte[] bArr5 = zzdl.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zzfw.zzd(obj, j);
                    byte[] bArr6 = zzdl.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objZzf2 = zzfw.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = zzfw.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzdl.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzdl.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzdl.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzdl.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzdl.zza(zzN(obj, j));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) zzfw.zzf(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzfw.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzfw.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzdl.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzdl.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzfw.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i3 * 53) + this.zzm.zzd(obj).hashCode();
        if (!this.zzh) {
            return iHashCode2;
        }
        this.zzn.zza(obj);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:562:0x0cee, code lost:
    
        if (r6 == 1048575) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0cf0, code lost:
    
        r13.putInt(r7, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0cf4, code lost:
    
        r3 = r0.zzj;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x0cf8, code lost:
    
        if (r3 >= r0.zzk) goto L681;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0cfa, code lost:
    
        r5 = r0.zzi;
        r6 = r0.zzc;
        r5 = r5[r3];
        r6 = r6[r5];
        r6 = com.google.android.gms.internal.play_billing.zzfw.zzf(r7, r0.zzs(r5) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0d0c, code lost:
    
        if (r6 != null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0d13, code lost:
    
        if (r0.zzu(r5) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0d15, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0d18, code lost:
    
        r6 = (com.google.android.gms.internal.play_billing.zzee) r6;
        r1 = (com.google.android.gms.internal.play_billing.zzed) r0.zzw(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0d20, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0d21, code lost:
    
        if (r8 != 0) goto L581;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x0d25, code lost:
    
        if (r1 != r37) goto L579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0d2c, code lost:
    
        throw com.google.android.gms.internal.play_billing.zzdn.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0d2f, code lost:
    
        if (r1 > r37) goto L585;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x0d31, code lost:
    
        if (r4 != r8) goto L585;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0d33, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0d38, code lost:
    
        throw com.google.android.gms.internal.play_billing.zzdn.zze();
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x09b6 A[PHI: r0 r7 r8 r9 r10 r11 r13
  0x09b6: PHI (r0v32 com.google.android.gms.internal.play_billing.zzen<T>) = 
  (r0v1 com.google.android.gms.internal.play_billing.zzen<T>)
  (r0v1 com.google.android.gms.internal.play_billing.zzen<T>)
  (r0v1 com.google.android.gms.internal.play_billing.zzen<T>)
  (r0v1 com.google.android.gms.internal.play_billing.zzen<T>)
  (r0v8 com.google.android.gms.internal.play_billing.zzen<T>)
  (r0v31 com.google.android.gms.internal.play_billing.zzen<T>)
  (r0v1 com.google.android.gms.internal.play_billing.zzen<T>)
 binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]
  0x09b6: PHI (r7v28 int) = (r7v7 int), (r7v8 int), (r7v9 int), (r7v14 int), (r7v18 int), (r7v23 int), (r7v32 int) binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]
  0x09b6: PHI (r8v73 int) = (r8v52 int), (r8v53 int), (r8v54 int), (r8v56 int), (r8v63 int), (r8v71 int), (r8v76 int) binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]
  0x09b6: PHI (r9v59 int) = (r9v32 int), (r9v33 int), (r9v34 int), (r9v39 int), (r9v46 int), (r9v54 int), (r9v61 int) binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]
  0x09b6: PHI (r10v76 int) = (r10v37 int), (r10v38 int), (r10v39 int), (r10v53 int), (r10v67 int), (r10v74 int), (r10v79 int) binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]
  0x09b6: PHI (r11v34 sun.misc.Unsafe) = 
  (r11v10 sun.misc.Unsafe)
  (r11v11 sun.misc.Unsafe)
  (r11v12 sun.misc.Unsafe)
  (r11v14 sun.misc.Unsafe)
  (r11v22 sun.misc.Unsafe)
  (r11v29 sun.misc.Unsafe)
  (r11v36 sun.misc.Unsafe)
 binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]
  0x09b6: PHI (r13v52 com.google.android.gms.internal.play_billing.zzbp) = 
  (r13v36 com.google.android.gms.internal.play_billing.zzbp)
  (r13v37 com.google.android.gms.internal.play_billing.zzbp)
  (r13v38 com.google.android.gms.internal.play_billing.zzbp)
  (r13v43 com.google.android.gms.internal.play_billing.zzbp)
  (r13v48 com.google.android.gms.internal.play_billing.zzbp)
  (r13v50 com.google.android.gms.internal.play_billing.zzbp)
  (r13v54 com.google.android.gms.internal.play_billing.zzbp)
 binds: [B:440:0x096f, B:424:0x0917, B:408:0x08c6, B:333:0x076e, B:284:0x06a8, B:251:0x0607, B:184:0x0487] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0c68 A[PHI: r1 r4 r5 r6 r9 r20
  0x0c68: PHI (r1v191 int) = 
  (r1v167 int)
  (r1v168 int)
  (r1v169 int)
  (r1v170 int)
  (r1v171 int)
  (r1v172 int)
  (r1v175 int)
  (r1v184 int)
  (r1v192 int)
 binds: [B:540:0x0c51, B:537:0x0c30, B:533:0x0c0f, B:530:0x0bf2, B:527:0x0bd5, B:524:0x0bb7, B:522:0x0baa, B:500:0x0b3c, B:467:0x0a27] A[DONT_GENERATE, DONT_INLINE]
  0x0c68: PHI (r4v88 int) = (r4v59 int), (r4v60 int), (r4v61 int), (r4v62 int), (r4v63 int), (r4v64 int), (r4v67 int), (r4v80 int), (r4v89 int) binds: [B:540:0x0c51, B:537:0x0c30, B:533:0x0c0f, B:530:0x0bf2, B:527:0x0bd5, B:524:0x0bb7, B:522:0x0baa, B:500:0x0b3c, B:467:0x0a27] A[DONT_GENERATE, DONT_INLINE]
  0x0c68: PHI (r5v122 com.google.android.gms.internal.play_billing.zzbp) = 
  (r5v106 com.google.android.gms.internal.play_billing.zzbp)
  (r5v107 com.google.android.gms.internal.play_billing.zzbp)
  (r5v108 com.google.android.gms.internal.play_billing.zzbp)
  (r5v109 com.google.android.gms.internal.play_billing.zzbp)
  (r5v110 com.google.android.gms.internal.play_billing.zzbp)
  (r5v111 com.google.android.gms.internal.play_billing.zzbp)
  (r5v114 com.google.android.gms.internal.play_billing.zzbp)
  (r5v118 com.google.android.gms.internal.play_billing.zzbp)
  (r5v123 com.google.android.gms.internal.play_billing.zzbp)
 binds: [B:540:0x0c51, B:537:0x0c30, B:533:0x0c0f, B:530:0x0bf2, B:527:0x0bd5, B:524:0x0bb7, B:522:0x0baa, B:500:0x0b3c, B:467:0x0a27] A[DONT_GENERATE, DONT_INLINE]
  0x0c68: PHI (r6v98 byte[]) = 
  (r6v78 byte[])
  (r6v79 byte[])
  (r6v80 byte[])
  (r6v81 byte[])
  (r6v82 byte[])
  (r6v83 byte[])
  (r6v86 byte[])
  (r6v91 byte[])
  (r6v99 byte[])
 binds: [B:540:0x0c51, B:537:0x0c30, B:533:0x0c0f, B:530:0x0bf2, B:527:0x0bd5, B:524:0x0bb7, B:522:0x0baa, B:500:0x0b3c, B:467:0x0a27] A[DONT_GENERATE, DONT_INLINE]
  0x0c68: PHI (r9v90 int) = (r9v64 int), (r9v65 int), (r9v66 int), (r9v67 int), (r9v68 int), (r9v69 int), (r9v72 int), (r9v82 int), (r9v91 int) binds: [B:540:0x0c51, B:537:0x0c30, B:533:0x0c0f, B:530:0x0bf2, B:527:0x0bd5, B:524:0x0bb7, B:522:0x0baa, B:500:0x0b3c, B:467:0x0a27] A[DONT_GENERATE, DONT_INLINE]
  0x0c68: PHI (r20v36 int) = 
  (r20v16 int)
  (r20v17 int)
  (r20v18 int)
  (r20v19 int)
  (r20v20 int)
  (r20v21 int)
  (r20v24 int)
  (r20v30 int)
  (r20v37 int)
 binds: [B:540:0x0c51, B:537:0x0c30, B:533:0x0c0f, B:530:0x0bf2, B:527:0x0bd5, B:524:0x0bb7, B:522:0x0baa, B:500:0x0b3c, B:467:0x0a27] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0c89 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0c98  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0cbf  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x09b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0c6b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:668:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0c82 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzbp zzbpVar) throws IOException {
        int i4;
        Unsafe unsafe;
        int iZzi;
        int i5;
        int i6;
        int iZzq;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Unsafe unsafe2;
        zzbp zzbpVar2;
        int i12;
        int i13;
        Unsafe unsafe3;
        zzcp zzcpVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Unsafe unsafe4;
        zzbp zzbpVar3;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        zzbp zzbpVar4;
        Unsafe unsafe5;
        int i30;
        int i31;
        int iZzf;
        zzbp zzbpVar5;
        int i32;
        int i33;
        int i34;
        int iZzj;
        int i35;
        int iZzh;
        zzbp zzbpVar6;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        byte[] bArr2;
        int iZzh2;
        int iZzk;
        int i41;
        byte[] bArr3;
        zzbp zzbpVar7;
        zzen<T> zzenVar = this;
        Object obj2 = obj;
        byte[] bArr4 = bArr;
        int i42 = i2;
        int i43 = i3;
        zzbp zzbpVar8 = zzbpVar;
        zzA(obj);
        Unsafe unsafe6 = zzb;
        int i44 = 0;
        int iZzg = i;
        int i45 = 0;
        int i46 = 0;
        int i47 = 0;
        int i48 = -1;
        int i49 = 1048575;
        while (true) {
            if (iZzg < i42) {
                int i50 = iZzg + 1;
                byte b = bArr4[iZzg];
                if (b < 0) {
                    iZzi = zzbq.zzi(b, bArr4, i50, zzbpVar8);
                    i46 = zzbpVar8.zza;
                } else {
                    i46 = b;
                    iZzi = i50;
                }
                int i51 = i46 >>> 3;
                if (i51 > i48) {
                    iZzq = (i51 < zzenVar.zze || i51 > zzenVar.zzf) ? -1 : zzenVar.zzq(i51, i45 / 3);
                } else if (i51 < zzenVar.zze || i51 > zzenVar.zzf) {
                    i5 = -1;
                    i6 = -1;
                    if (i6 != i5) {
                        i7 = iZzi;
                        i8 = i47;
                        i9 = i49;
                        i10 = i51;
                        i11 = i44;
                        unsafe2 = unsafe6;
                        zzbpVar2 = zzbpVar8;
                        i4 = i43;
                    } else {
                        int i52 = i46 & 7;
                        int[] iArr = zzenVar.zzc;
                        int i53 = iArr[i6 + 1];
                        int i54 = i46;
                        int iZzr = zzr(i53);
                        long j = i53 & 1048575;
                        if (iZzr <= 17) {
                            int i55 = iArr[i6 + 2];
                            int i56 = 1 << (i55 >>> 20);
                            int i57 = i55 & 1048575;
                            if (i57 != i49) {
                                if (i49 != 1048575) {
                                    unsafe6.putInt(obj2, i49, i47);
                                }
                                i47 = i57 == 1048575 ? 0 : unsafe6.getInt(obj2, i57);
                                i9 = i57;
                            } else {
                                i9 = i49;
                            }
                            switch (iZzr) {
                                case 0:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 != 1) {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4 && i4 != 0) {
                                            iZzg = i7;
                                            i49 = i9;
                                            i47 = i8;
                                            unsafe = unsafe2;
                                            break;
                                        } else {
                                            if (!zzenVar.zzh || (zzcpVar = zzbpVar2.zzd) == zzcp.zza) {
                                                i12 = i10;
                                                i13 = i46;
                                                unsafe3 = unsafe2;
                                                iZzg = zzbq.zzg(i13, bArr, i7, i2, zzd(obj), zzbpVar);
                                            } else {
                                                if (zzcpVar.zzb(zzenVar.zzg, i10) != null) {
                                                    throw null;
                                                }
                                                i12 = i10;
                                                i13 = i46;
                                                unsafe3 = unsafe2;
                                                iZzg = zzbq.zzg(i46, bArr, i7, i2, zzd(obj), zzbpVar);
                                            }
                                            bArr4 = bArr;
                                            i42 = i2;
                                            i45 = i44;
                                            i48 = i12;
                                            i46 = i13;
                                            unsafe6 = unsafe3;
                                            i49 = i9;
                                            i44 = i11;
                                            i47 = i8;
                                            zzbpVar8 = zzbpVar;
                                            i43 = i4;
                                        }
                                    } else {
                                        iZzg = i14 + 8;
                                        i47 |= i56;
                                        zzfw.zzo(obj2, j, Double.longBitsToDouble(zzbq.zzn(bArr4, i14)));
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    }
                                    break;
                                case 1:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 5) {
                                        iZzg = i14 + 4;
                                        i47 |= i56;
                                        zzfw.zzp(obj2, j, Float.intBitsToFloat(zzbq.zzb(bArr4, i14)));
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                            i12 = i10;
                                            i13 = i46;
                                            unsafe3 = unsafe2;
                                            iZzg = zzbq.zzg(i13, bArr, i7, i2, zzd(obj), zzbpVar);
                                            bArr4 = bArr;
                                            i42 = i2;
                                            i45 = i44;
                                            i48 = i12;
                                            i46 = i13;
                                            unsafe6 = unsafe3;
                                            i49 = i9;
                                            i44 = i11;
                                            i47 = i8;
                                            zzbpVar8 = zzbpVar;
                                            i43 = i4;
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 0) {
                                        int i58 = i47 | i56;
                                        int iZzk2 = zzbq.zzk(bArr4, i14, zzbpVar8);
                                        unsafe6.putLong(obj, j, zzbpVar8.zzb);
                                        i47 = i58;
                                        iZzg = iZzk2;
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 0) {
                                        i47 |= i56;
                                        iZzg = zzbq.zzh(bArr4, i14, zzbpVar8);
                                        unsafe6.putInt(obj2, j, zzbpVar8.zza);
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 1) {
                                        unsafe6.putLong(obj, j, zzbq.zzn(bArr4, i14));
                                        iZzg = i14 + 8;
                                        i47 = i56 | i47;
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 5) {
                                        iZzg = i14 + 4;
                                        i47 |= i56;
                                        unsafe6.putInt(obj2, j, zzbq.zzb(bArr4, i14));
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 7:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 0) {
                                        i47 |= i56;
                                        iZzg = zzbq.zzk(bArr4, i14, zzbpVar8);
                                        zzfw.zzm(obj2, j, zzbpVar8.zzb != 0);
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 8:
                                    int i59 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    if (i52 == 2) {
                                        if ((i53 & 536870912) != 0) {
                                            iZzg = zzbq.zzh(bArr4, i59, zzbpVar8);
                                            int i60 = zzbpVar8.zza;
                                            if (i60 < 0) {
                                                throw zzdn.zzd();
                                            }
                                            int i61 = i47 | i56;
                                            if (i60 == 0) {
                                                zzbpVar8.zzc = "";
                                                i22 = i61;
                                                i44 = 0;
                                            } else {
                                                int i62 = zzgb.zza;
                                                int length = bArr4.length;
                                                if ((((length - iZzg) - i60) | iZzg | i60) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzg), Integer.valueOf(i60)));
                                                }
                                                int i63 = iZzg + i60;
                                                char[] cArr = new char[i60];
                                                int i64 = 0;
                                                while (iZzg < i63) {
                                                    byte b2 = bArr4[iZzg];
                                                    if (zzfx.zzd(b2)) {
                                                        iZzg++;
                                                        cArr[i64] = (char) b2;
                                                        i64++;
                                                    } else {
                                                        while (iZzg < i63) {
                                                            int i65 = iZzg + 1;
                                                            byte b3 = bArr4[iZzg];
                                                            if (zzfx.zzd(b3)) {
                                                                int i66 = i64 + 1;
                                                                cArr[i64] = (char) b3;
                                                                iZzg = i65;
                                                                while (true) {
                                                                    i64 = i66;
                                                                    if (iZzg < i63) {
                                                                        byte b4 = bArr4[iZzg];
                                                                        if (zzfx.zzd(b4)) {
                                                                            iZzg++;
                                                                            i66 = i64 + 1;
                                                                            cArr[i64] = (char) b4;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (b3 >= -32) {
                                                                if (b3 >= -16) {
                                                                    i23 = i61;
                                                                    if (i65 >= i63 - 2) {
                                                                        throw zzdn.zzc();
                                                                    }
                                                                    int i67 = i65 + 1;
                                                                    byte b5 = bArr4[i65];
                                                                    int i68 = i67 + 1;
                                                                    zzfx.zza(b3, b5, bArr4[i67], bArr4[i68], cArr, i64);
                                                                    i64 += 2;
                                                                    iZzg = i68 + 1;
                                                                } else {
                                                                    if (i65 >= i63 - 1) {
                                                                        throw zzdn.zzc();
                                                                    }
                                                                    int i69 = i65 + 1;
                                                                    i23 = i61;
                                                                    zzfx.zzb(b3, bArr4[i65], bArr4[i69], cArr, i64);
                                                                    i64++;
                                                                    iZzg = i69 + 1;
                                                                }
                                                                i61 = i23;
                                                            } else {
                                                                if (i65 >= i63) {
                                                                    throw zzdn.zzc();
                                                                }
                                                                zzfx.zzc(b3, bArr4[i65], cArr, i64);
                                                                i64++;
                                                                iZzg = i65 + 1;
                                                            }
                                                        }
                                                        i22 = i61;
                                                        i44 = 0;
                                                        zzbpVar8.zzc = new String(cArr, 0, i64);
                                                        iZzg = i63;
                                                    }
                                                }
                                                while (iZzg < i63) {
                                                }
                                                i22 = i61;
                                                i44 = 0;
                                                zzbpVar8.zzc = new String(cArr, 0, i64);
                                                iZzg = i63;
                                            }
                                            i47 = i22;
                                        } else {
                                            i44 = 0;
                                            iZzg = zzbq.zzh(bArr4, i59, zzbpVar8);
                                            int i70 = zzbpVar8.zza;
                                            if (i70 < 0) {
                                                throw zzdn.zzd();
                                            }
                                            i47 |= i56;
                                            if (i70 == 0) {
                                                zzbpVar8.zzc = "";
                                            } else {
                                                zzbpVar8.zzc = new String(bArr4, iZzg, i70, zzdl.zzb);
                                                iZzg += i70;
                                            }
                                        }
                                        unsafe6.putObject(obj2, j, zzbpVar8.zzc);
                                        i46 = i16;
                                        i45 = i15;
                                        i49 = i9;
                                        i48 = i51;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i17 = i47;
                                        i18 = i59;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        i11 = 0;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 9:
                                    i24 = i6;
                                    i25 = i54;
                                    if (i52 == 2) {
                                        int i71 = i47 | i56;
                                        Object objZzx = zzenVar.zzx(obj2, i24);
                                        iZzg = zzbq.zzm(objZzx, zzenVar.zzv(i24), bArr, iZzi, i2, zzbpVar);
                                        zzenVar.zzF(obj2, i24, objZzx);
                                        i47 = i71;
                                        i46 = i25;
                                        i45 = i24;
                                        i49 = i9;
                                        i48 = i51;
                                        i44 = 0;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i18 = iZzi;
                                        i17 = i47;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i25;
                                        i20 = i24;
                                        i21 = i51;
                                        i11 = 0;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 10:
                                    i24 = i6;
                                    i25 = i54;
                                    if (i52 == 2) {
                                        i47 |= i56;
                                        iZzg = zzbq.zza(bArr4, iZzi, zzbpVar8);
                                        unsafe6.putObject(obj2, j, zzbpVar8.zzc);
                                        i46 = i25;
                                        i45 = i24;
                                        i49 = i9;
                                        i48 = i51;
                                        i44 = 0;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i18 = iZzi;
                                        i17 = i47;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i25;
                                        i20 = i24;
                                        i21 = i51;
                                        i11 = 0;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 12:
                                    i24 = i6;
                                    i25 = i54;
                                    if (i52 == 0) {
                                        iZzg = zzbq.zzh(bArr4, iZzi, zzbpVar8);
                                        int i72 = zzbpVar8.zza;
                                        zzdh zzdhVarZzu = zzenVar.zzu(i24);
                                        if ((i53 & Integer.MIN_VALUE) == 0 || zzdhVarZzu == null || zzdhVarZzu.zza(i72)) {
                                            i47 |= i56;
                                            unsafe6.putInt(obj2, j, i72);
                                        } else {
                                            zzd(obj).zzj(i25, Long.valueOf(i72));
                                        }
                                        i46 = i25;
                                        i45 = i24;
                                        i49 = i9;
                                        i48 = i51;
                                        i44 = 0;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i18 = iZzi;
                                        i17 = i47;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i25;
                                        i20 = i24;
                                        i21 = i51;
                                        i11 = 0;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 15:
                                    i24 = i6;
                                    i25 = i54;
                                    if (i52 == 0) {
                                        i47 |= i56;
                                        iZzg = zzbq.zzh(bArr4, iZzi, zzbpVar8);
                                        unsafe6.putInt(obj2, j, zzcg.zzb(zzbpVar8.zza));
                                        i46 = i25;
                                        i45 = i24;
                                        i49 = i9;
                                        i48 = i51;
                                        i44 = 0;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i18 = iZzi;
                                        i17 = i47;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i25;
                                        i20 = i24;
                                        i21 = i51;
                                        i11 = 0;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                case 16:
                                    if (i52 == 0) {
                                        int i73 = i47 | i56;
                                        int iZzk3 = zzbq.zzk(bArr4, iZzi, zzbpVar8);
                                        i24 = i6;
                                        i25 = i54;
                                        unsafe6.putLong(obj, j, zzcg.zzc(zzbpVar8.zzb));
                                        i47 = i73;
                                        iZzg = iZzk3;
                                        i46 = i25;
                                        i45 = i24;
                                        i49 = i9;
                                        i48 = i51;
                                        i44 = 0;
                                        i42 = i2;
                                        i43 = i3;
                                    } else {
                                        i18 = iZzi;
                                        i20 = i6;
                                        i17 = i47;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i54;
                                        i21 = i51;
                                        i11 = 0;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                                default:
                                    i14 = iZzi;
                                    i15 = i6;
                                    i16 = i54;
                                    i44 = 0;
                                    if (i52 == 3) {
                                        Object objZzx2 = zzenVar.zzx(obj2, i15);
                                        int iZzl = zzbq.zzl(objZzx2, zzenVar.zzv(i15), bArr, i14, i2, (i51 << 3) | 4, zzbpVar);
                                        zzenVar.zzF(obj2, i15, objZzx2);
                                        i43 = i3;
                                        zzbpVar8 = zzbpVar;
                                        i42 = i2;
                                        i48 = i51;
                                        unsafe6 = unsafe6;
                                        i45 = i15;
                                        iZzg = iZzl;
                                        i49 = i9;
                                        i44 = 0;
                                        i46 = i16;
                                        i47 |= i56;
                                    } else {
                                        i17 = i47;
                                        i18 = i14;
                                        i11 = i44;
                                        unsafe4 = unsafe6;
                                        zzbpVar3 = zzbpVar8;
                                        i19 = i16;
                                        i20 = i15;
                                        i21 = i51;
                                        unsafe2 = unsafe4;
                                        i44 = i20;
                                        i8 = i17;
                                        i46 = i19;
                                        i4 = i3;
                                        zzbpVar2 = zzbpVar3;
                                        i10 = i21;
                                        i7 = i18;
                                        if (i46 != i4) {
                                        }
                                        if (zzenVar.zzh) {
                                        }
                                    }
                                    break;
                            }
                        } else {
                            i9 = i49;
                            int i74 = i54;
                            i11 = 0;
                            int i75 = i6;
                            i8 = i47;
                            Unsafe unsafe7 = unsafe6;
                            i42 = i2;
                            int i76 = iZzi;
                            zzbp zzbpVar9 = zzbpVar8;
                            if (iZzr != 27) {
                                if (iZzr <= 49) {
                                    long j2 = i53;
                                    Unsafe unsafe8 = zzb;
                                    zzdk zzdkVar = (zzdk) unsafe8.getObject(obj2, j);
                                    if (zzdkVar.zzc()) {
                                        i26 = i51;
                                    } else {
                                        int size = zzdkVar.size();
                                        i26 = i51;
                                        zzdk zzdkVarZzd = zzdkVar.zzd(size != 0 ? size + size : 10);
                                        unsafe8.putObject(obj2, j, zzdkVarZzd);
                                        zzdkVar = zzdkVarZzd;
                                    }
                                    switch (iZzr) {
                                        case 18:
                                        case 35:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe6 = unsafe7;
                                            i44 = i75;
                                            i29 = i26;
                                            zzbpVar4 = zzbpVar9;
                                            if (i52 == 2) {
                                                zzcm zzcmVar = (zzcm) zzdkVar;
                                                iZzg = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                int i77 = zzbpVar4.zza + iZzg;
                                                while (iZzg < i77) {
                                                    zzcmVar.zze(Double.longBitsToDouble(zzbq.zzn(bArr4, iZzg)));
                                                    iZzg += 8;
                                                }
                                                if (iZzg != i77) {
                                                    throw zzdn.zzg();
                                                }
                                            } else if (i52 == 1) {
                                                iZzg = i27 + 8;
                                                zzcm zzcmVar2 = (zzcm) zzdkVar;
                                                zzcmVar2.zze(Double.longBitsToDouble(zzbq.zzn(bArr4, i27)));
                                                while (iZzg < i42) {
                                                    int iZzh3 = zzbq.zzh(bArr4, iZzg, zzbpVar4);
                                                    if (i28 == zzbpVar4.zza) {
                                                        zzcmVar2.zze(Double.longBitsToDouble(zzbq.zzn(bArr4, iZzh3)));
                                                        iZzg = iZzh3 + 8;
                                                    }
                                                }
                                            } else {
                                                iZzg = i27;
                                            }
                                            if (iZzg == i27) {
                                                obj2 = obj;
                                                i7 = iZzg;
                                                i10 = i29;
                                                i46 = i28;
                                                unsafe2 = unsafe6;
                                                zzbpVar2 = zzbpVar4;
                                                i4 = i3;
                                                break;
                                            } else {
                                                obj2 = obj;
                                                i48 = i29;
                                                i46 = i28;
                                                i45 = i44;
                                                zzbpVar8 = zzbpVar4;
                                                i49 = i9;
                                                i44 = 0;
                                                i47 = i8;
                                                i43 = i3;
                                            }
                                        case 19:
                                        case 36:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe6 = unsafe7;
                                            i44 = i75;
                                            i29 = i26;
                                            zzbpVar4 = zzbpVar9;
                                            if (i52 == 2) {
                                                zzcw zzcwVar = (zzcw) zzdkVar;
                                                iZzg = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                int i78 = zzbpVar4.zza + iZzg;
                                                while (iZzg < i78) {
                                                    zzcwVar.zze(Float.intBitsToFloat(zzbq.zzb(bArr4, iZzg)));
                                                    iZzg += 4;
                                                }
                                                if (iZzg != i78) {
                                                    throw zzdn.zzg();
                                                }
                                            } else if (i52 == 5) {
                                                iZzg = i27 + 4;
                                                zzcw zzcwVar2 = (zzcw) zzdkVar;
                                                zzcwVar2.zze(Float.intBitsToFloat(zzbq.zzb(bArr4, i27)));
                                                while (iZzg < i42) {
                                                    int iZzh4 = zzbq.zzh(bArr4, iZzg, zzbpVar4);
                                                    if (i28 == zzbpVar4.zza) {
                                                        zzcwVar2.zze(Float.intBitsToFloat(zzbq.zzb(bArr4, iZzh4)));
                                                        iZzg = iZzh4 + 4;
                                                    }
                                                }
                                            }
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe6 = unsafe7;
                                            i44 = i75;
                                            i29 = i26;
                                            zzbpVar4 = zzbpVar9;
                                            if (i52 == 2) {
                                                zzdz zzdzVar = (zzdz) zzdkVar;
                                                iZzg = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                int i79 = zzbpVar4.zza + iZzg;
                                                while (iZzg < i79) {
                                                    iZzg = zzbq.zzk(bArr4, iZzg, zzbpVar4);
                                                    zzdzVar.zzf(zzbpVar4.zzb);
                                                }
                                                if (iZzg != i79) {
                                                    throw zzdn.zzg();
                                                }
                                            } else if (i52 == 0) {
                                                zzdz zzdzVar2 = (zzdz) zzdkVar;
                                                iZzg = zzbq.zzk(bArr4, i27, zzbpVar4);
                                                zzdzVar2.zzf(zzbpVar4.zzb);
                                                while (iZzg < i42) {
                                                    int iZzh5 = zzbq.zzh(bArr4, iZzg, zzbpVar4);
                                                    if (i28 == zzbpVar4.zza) {
                                                        iZzg = zzbq.zzk(bArr4, iZzh5, zzbpVar4);
                                                        zzdzVar2.zzf(zzbpVar4.zzb);
                                                    }
                                                }
                                            }
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe5 = unsafe7;
                                            i30 = i75;
                                            zzbpVar4 = zzbpVar9;
                                            i31 = i26;
                                            if (i52 == 2) {
                                                iZzf = zzbq.zzf(bArr4, i27, zzdkVar, zzbpVar4);
                                                i29 = i31;
                                                iZzg = iZzf;
                                                i44 = i30;
                                                unsafe6 = unsafe5;
                                                if (iZzg == i27) {
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    i29 = i31;
                                                    i44 = i30;
                                                    unsafe6 = unsafe5;
                                                    iZzg = zzbq.zzj(i28, bArr, i27, i2, zzdkVar, zzbpVar);
                                                    if (iZzg == i27) {
                                                    }
                                                }
                                                i29 = i31;
                                                i44 = i30;
                                                unsafe6 = unsafe5;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe5 = unsafe7;
                                            i30 = i75;
                                            zzbpVar4 = zzbpVar9;
                                            i31 = i26;
                                            if (i52 == 2) {
                                                zzdz zzdzVar3 = (zzdz) zzdkVar;
                                                iZzf = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                int i80 = zzbpVar4.zza + iZzf;
                                                while (iZzf < i80) {
                                                    zzdzVar3.zzf(zzbq.zzn(bArr4, iZzf));
                                                    iZzf += 8;
                                                }
                                                if (iZzf != i80) {
                                                    throw zzdn.zzg();
                                                }
                                            } else {
                                                if (i52 == 1) {
                                                    iZzf = i27 + 8;
                                                    zzdz zzdzVar4 = (zzdz) zzdkVar;
                                                    zzdzVar4.zzf(zzbq.zzn(bArr4, i27));
                                                    while (iZzf < i42) {
                                                        int iZzh6 = zzbq.zzh(bArr4, iZzf, zzbpVar4);
                                                        if (i28 == zzbpVar4.zza) {
                                                            zzdzVar4.zzf(zzbq.zzn(bArr4, iZzh6));
                                                            iZzf = iZzh6 + 8;
                                                        }
                                                    }
                                                }
                                                i29 = i31;
                                                i44 = i30;
                                                unsafe6 = unsafe5;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            i29 = i31;
                                            iZzg = iZzf;
                                            i44 = i30;
                                            unsafe6 = unsafe5;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe5 = unsafe7;
                                            i30 = i75;
                                            zzbpVar4 = zzbpVar9;
                                            i31 = i26;
                                            if (i52 == 2) {
                                                zzde zzdeVar = (zzde) zzdkVar;
                                                iZzf = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                int i81 = zzbpVar4.zza + iZzf;
                                                while (iZzf < i81) {
                                                    zzdeVar.zzh(zzbq.zzb(bArr4, iZzf));
                                                    iZzf += 4;
                                                }
                                                if (iZzf != i81) {
                                                    throw zzdn.zzg();
                                                }
                                            } else {
                                                if (i52 == 5) {
                                                    iZzf = i27 + 4;
                                                    zzde zzdeVar2 = (zzde) zzdkVar;
                                                    zzdeVar2.zzh(zzbq.zzb(bArr4, i27));
                                                    while (iZzf < i42) {
                                                        int iZzh7 = zzbq.zzh(bArr4, iZzf, zzbpVar4);
                                                        if (i28 == zzbpVar4.zza) {
                                                            zzdeVar2.zzh(zzbq.zzb(bArr4, iZzh7));
                                                            iZzf = iZzh7 + 4;
                                                        }
                                                    }
                                                }
                                                i29 = i31;
                                                i44 = i30;
                                                unsafe6 = unsafe5;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            i29 = i31;
                                            iZzg = iZzf;
                                            i44 = i30;
                                            unsafe6 = unsafe5;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe5 = unsafe7;
                                            i30 = i75;
                                            zzbpVar4 = zzbpVar9;
                                            i31 = i26;
                                            if (i52 == 2) {
                                                zzbr zzbrVar = (zzbr) zzdkVar;
                                                iZzf = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                int i82 = zzbpVar4.zza + iZzf;
                                                while (iZzf < i82) {
                                                    iZzf = zzbq.zzk(bArr4, iZzf, zzbpVar4);
                                                    zzbrVar.zze(zzbpVar4.zzb != 0);
                                                }
                                                if (iZzf != i82) {
                                                    throw zzdn.zzg();
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    zzbr zzbrVar2 = (zzbr) zzdkVar;
                                                    iZzf = zzbq.zzk(bArr4, i27, zzbpVar4);
                                                    zzbrVar2.zze(zzbpVar4.zzb != 0);
                                                    while (iZzf < i42) {
                                                        int iZzh8 = zzbq.zzh(bArr4, iZzf, zzbpVar4);
                                                        if (i28 == zzbpVar4.zza) {
                                                            iZzf = zzbq.zzk(bArr4, iZzh8, zzbpVar4);
                                                            zzbrVar2.zze(zzbpVar4.zzb != 0);
                                                        }
                                                    }
                                                }
                                                i29 = i31;
                                                i44 = i30;
                                                unsafe6 = unsafe5;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            i29 = i31;
                                            iZzg = iZzf;
                                            i44 = i30;
                                            unsafe6 = unsafe5;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 26:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe5 = unsafe7;
                                            i30 = i75;
                                            zzbpVar4 = zzbpVar9;
                                            i31 = i26;
                                            if (i52 == 2) {
                                                if ((j2 & 536870912) == 0) {
                                                    iZzf = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                    int i83 = zzbpVar4.zza;
                                                    if (i83 < 0) {
                                                        throw zzdn.zzd();
                                                    }
                                                    if (i83 == 0) {
                                                        zzdkVar.add("");
                                                    } else {
                                                        zzdkVar.add(new String(bArr4, iZzf, i83, zzdl.zzb));
                                                        iZzf += i83;
                                                    }
                                                    while (iZzf < i42) {
                                                        int iZzh9 = zzbq.zzh(bArr4, iZzf, zzbpVar4);
                                                        if (i28 == zzbpVar4.zza) {
                                                            iZzf = zzbq.zzh(bArr4, iZzh9, zzbpVar4);
                                                            int i84 = zzbpVar4.zza;
                                                            if (i84 < 0) {
                                                                throw zzdn.zzd();
                                                            }
                                                            if (i84 == 0) {
                                                                zzdkVar.add("");
                                                            } else {
                                                                zzdkVar.add(new String(bArr4, iZzf, i84, zzdl.zzb));
                                                                iZzf += i84;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iZzf = zzbq.zzh(bArr4, i27, zzbpVar4);
                                                    int i85 = zzbpVar4.zza;
                                                    if (i85 < 0) {
                                                        throw zzdn.zzd();
                                                    }
                                                    if (i85 == 0) {
                                                        zzdkVar.add("");
                                                    } else {
                                                        int i86 = iZzf + i85;
                                                        if (!zzgb.zze(bArr4, iZzf, i86)) {
                                                            throw zzdn.zzc();
                                                        }
                                                        zzdkVar.add(new String(bArr4, iZzf, i85, zzdl.zzb));
                                                        iZzf = i86;
                                                    }
                                                    while (iZzf < i42) {
                                                        int iZzh10 = zzbq.zzh(bArr4, iZzf, zzbpVar4);
                                                        if (i28 == zzbpVar4.zza) {
                                                            iZzf = zzbq.zzh(bArr4, iZzh10, zzbpVar4);
                                                            int i87 = zzbpVar4.zza;
                                                            if (i87 < 0) {
                                                                throw zzdn.zzd();
                                                            }
                                                            if (i87 == 0) {
                                                                zzdkVar.add("");
                                                            } else {
                                                                int i88 = iZzf + i87;
                                                                if (!zzgb.zze(bArr4, iZzf, i88)) {
                                                                    throw zzdn.zzc();
                                                                }
                                                                zzdkVar.add(new String(bArr4, iZzf, i87, zzdl.zzb));
                                                                iZzf = i88;
                                                            }
                                                        }
                                                    }
                                                }
                                                i29 = i31;
                                                iZzg = iZzf;
                                                i44 = i30;
                                                unsafe6 = unsafe5;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            i29 = i31;
                                            i44 = i30;
                                            unsafe6 = unsafe5;
                                            iZzg = i27;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 27:
                                            zzbpVar5 = zzbpVar9;
                                            i32 = i74;
                                            i33 = i75;
                                            i34 = i26;
                                            if (i52 == 2) {
                                                zzenVar = this;
                                                i27 = i76;
                                                int iZze = zzbq.zze(zzenVar.zzv(i33), i32, bArr, i76, i2, zzdkVar, zzbpVar);
                                                zzbpVar4 = zzbpVar5;
                                                i44 = i33;
                                                unsafe6 = unsafe7;
                                                i28 = i32;
                                                i42 = i42;
                                                i29 = i34;
                                                iZzg = iZze;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            zzenVar = this;
                                            i27 = i76;
                                            zzbpVar4 = zzbpVar5;
                                            i44 = i33;
                                            i29 = i34;
                                            i28 = i32;
                                            unsafe6 = unsafe7;
                                            iZzg = i27;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 28:
                                            zzbpVar5 = zzbpVar9;
                                            i32 = i74;
                                            i33 = i75;
                                            i34 = i26;
                                            if (i52 == 2) {
                                                int iZzh11 = zzbq.zzh(bArr4, i76, zzbpVar5);
                                                int i89 = zzbpVar5.zza;
                                                if (i89 < 0) {
                                                    throw zzdn.zzd();
                                                }
                                                if (i89 > bArr4.length - iZzh11) {
                                                    throw zzdn.zzg();
                                                }
                                                if (i89 == 0) {
                                                    zzdkVar.add(zzcc.zzb);
                                                } else {
                                                    zzdkVar.add(zzcc.zzl(bArr4, iZzh11, i89));
                                                    iZzh11 += i89;
                                                }
                                                while (iZzh11 < i42) {
                                                    int iZzh12 = zzbq.zzh(bArr4, iZzh11, zzbpVar5);
                                                    if (i32 == zzbpVar5.zza) {
                                                        iZzh11 = zzbq.zzh(bArr4, iZzh12, zzbpVar5);
                                                        int i90 = zzbpVar5.zza;
                                                        if (i90 < 0) {
                                                            throw zzdn.zzd();
                                                        }
                                                        if (i90 > bArr4.length - iZzh11) {
                                                            throw zzdn.zzg();
                                                        }
                                                        if (i90 == 0) {
                                                            zzdkVar.add(zzcc.zzb);
                                                        } else {
                                                            zzdkVar.add(zzcc.zzl(bArr4, iZzh11, i90));
                                                            iZzh11 += i90;
                                                        }
                                                    } else {
                                                        iZzg = iZzh11;
                                                        i27 = i76;
                                                        zzenVar = this;
                                                        zzbpVar4 = zzbpVar5;
                                                        i44 = i33;
                                                        i29 = i34;
                                                        i28 = i32;
                                                        unsafe6 = unsafe7;
                                                        if (iZzg == i27) {
                                                        }
                                                    }
                                                }
                                                iZzg = iZzh11;
                                                i27 = i76;
                                                zzenVar = this;
                                                zzbpVar4 = zzbpVar5;
                                                i44 = i33;
                                                i29 = i34;
                                                i28 = i32;
                                                unsafe6 = unsafe7;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            zzenVar = this;
                                            i27 = i76;
                                            zzbpVar4 = zzbpVar5;
                                            i44 = i33;
                                            i29 = i34;
                                            i28 = i32;
                                            unsafe6 = unsafe7;
                                            iZzg = i27;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i32 = i74;
                                            if (i52 == 2) {
                                                iZzj = zzbq.zzf(bArr4, i76, zzdkVar, zzbpVar9);
                                                zzbpVar5 = zzbpVar9;
                                                i33 = i75;
                                                i34 = i26;
                                            } else if (i52 == 0) {
                                                zzbpVar5 = zzbpVar9;
                                                i34 = i26;
                                                i33 = i75;
                                                iZzj = zzbq.zzj(i32, bArr, i76, i2, zzdkVar, zzbpVar);
                                            } else {
                                                zzenVar = this;
                                                i28 = i32;
                                                i27 = i76;
                                                unsafe6 = unsafe7;
                                                i44 = i75;
                                                i29 = i26;
                                                zzbpVar4 = zzbpVar9;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            zzdh zzdhVarZzu2 = zzenVar.zzu(i33);
                                            zzfm zzfmVar = zzenVar.zzm;
                                            int i91 = zzex.zza;
                                            if (zzdhVarZzu2 == null) {
                                                i35 = iZzj;
                                            } else if (zzdkVar instanceof RandomAccess) {
                                                int size2 = zzdkVar.size();
                                                i35 = iZzj;
                                                Object objZzo = null;
                                                int i92 = 0;
                                                for (int i93 = 0; i93 < size2; i93++) {
                                                    int iIntValue = ((Integer) zzdkVar.get(i93)).intValue();
                                                    if (zzdhVarZzu2.zza(iIntValue)) {
                                                        if (i93 != i92) {
                                                            zzdkVar.set(i92, Integer.valueOf(iIntValue));
                                                        }
                                                        i92++;
                                                    } else {
                                                        objZzo = zzex.zzo(obj2, i34, iIntValue, objZzo, zzfmVar);
                                                    }
                                                }
                                                if (i92 != size2) {
                                                    zzdkVar.subList(i92, size2).clear();
                                                }
                                            } else {
                                                i35 = iZzj;
                                                Iterator it = zzdkVar.iterator();
                                                Object objZzo2 = null;
                                                while (it.hasNext()) {
                                                    int iIntValue2 = ((Integer) it.next()).intValue();
                                                    if (!zzdhVarZzu2.zza(iIntValue2)) {
                                                        objZzo2 = zzex.zzo(obj2, i34, iIntValue2, objZzo2, zzfmVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            zzenVar = this;
                                            iZzg = i35;
                                            i27 = i76;
                                            zzbpVar4 = zzbpVar5;
                                            i44 = i33;
                                            i29 = i34;
                                            i28 = i32;
                                            unsafe6 = unsafe7;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i32 = i74;
                                            if (i52 == 2) {
                                                zzde zzdeVar3 = (zzde) zzdkVar;
                                                iZzh = zzbq.zzh(bArr4, i76, zzbpVar9);
                                                int i94 = zzbpVar9.zza + iZzh;
                                                while (iZzh < i94) {
                                                    iZzh = zzbq.zzh(bArr4, iZzh, zzbpVar9);
                                                    zzdeVar3.zzh(zzcg.zzb(zzbpVar9.zza));
                                                }
                                                if (iZzh != i94) {
                                                    throw zzdn.zzg();
                                                }
                                            } else {
                                                if (i52 == 0) {
                                                    zzde zzdeVar4 = (zzde) zzdkVar;
                                                    iZzh = zzbq.zzh(bArr4, i76, zzbpVar9);
                                                    zzdeVar4.zzh(zzcg.zzb(zzbpVar9.zza));
                                                    while (iZzh < i42) {
                                                        int iZzh13 = zzbq.zzh(bArr4, iZzh, zzbpVar9);
                                                        if (i32 == zzbpVar9.zza) {
                                                            iZzh = zzbq.zzh(bArr4, iZzh13, zzbpVar9);
                                                            zzdeVar4.zzh(zzcg.zzb(zzbpVar9.zza));
                                                        }
                                                    }
                                                }
                                                i28 = i32;
                                                i27 = i76;
                                                unsafe6 = unsafe7;
                                                i44 = i75;
                                                i29 = i26;
                                                zzbpVar4 = zzbpVar9;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            i28 = i32;
                                            i27 = i76;
                                            unsafe6 = unsafe7;
                                            i44 = i75;
                                            i29 = i26;
                                            zzbpVar4 = zzbpVar9;
                                            iZzg = iZzh;
                                            if (iZzg == i27) {
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            if (i52 == 2) {
                                                zzdz zzdzVar5 = (zzdz) zzdkVar;
                                                iZzh = zzbq.zzh(bArr4, i76, zzbpVar9);
                                                int i95 = zzbpVar9.zza + iZzh;
                                                while (iZzh < i95) {
                                                    iZzh = zzbq.zzk(bArr4, iZzh, zzbpVar9);
                                                    zzdzVar5.zzf(zzcg.zzc(zzbpVar9.zzb));
                                                }
                                                if (iZzh != i95) {
                                                    throw zzdn.zzg();
                                                }
                                                i27 = i76;
                                                i28 = i74;
                                                unsafe6 = unsafe7;
                                                i44 = i75;
                                                i29 = i26;
                                                zzbpVar4 = zzbpVar9;
                                                iZzg = iZzh;
                                                if (iZzg == i27) {
                                                }
                                            } else if (i52 == 0) {
                                                zzdz zzdzVar6 = (zzdz) zzdkVar;
                                                iZzh = zzbq.zzk(bArr4, i76, zzbpVar9);
                                                zzdzVar6.zzf(zzcg.zzc(zzbpVar9.zzb));
                                                while (true) {
                                                    if (iZzh < i42) {
                                                        int iZzh14 = zzbq.zzh(bArr4, iZzh, zzbpVar9);
                                                        i32 = i74;
                                                        if (i32 == zzbpVar9.zza) {
                                                            iZzh = zzbq.zzk(bArr4, iZzh14, zzbpVar9);
                                                            zzdzVar6.zzf(zzcg.zzc(zzbpVar9.zzb));
                                                            i74 = i32;
                                                        }
                                                    } else {
                                                        i32 = i74;
                                                    }
                                                }
                                                i28 = i32;
                                                i27 = i76;
                                                unsafe6 = unsafe7;
                                                i44 = i75;
                                                i29 = i26;
                                                zzbpVar4 = zzbpVar9;
                                                iZzg = iZzh;
                                                if (iZzg == i27) {
                                                }
                                            } else {
                                                i27 = i76;
                                                i28 = i74;
                                                unsafe6 = unsafe7;
                                                i44 = i75;
                                                i29 = i26;
                                                zzbpVar4 = zzbpVar9;
                                                iZzg = i27;
                                                if (iZzg == i27) {
                                                }
                                            }
                                            break;
                                        default:
                                            i27 = i76;
                                            i28 = i74;
                                            unsafe6 = unsafe7;
                                            i44 = i75;
                                            i29 = i26;
                                            zzbpVar4 = zzbpVar9;
                                            if (i52 == 3) {
                                                int i96 = (i28 & (-8)) | 4;
                                                zzev zzevVarZzv = zzenVar.zzv(i44);
                                                iZzg = zzbq.zzc(zzevVarZzv, bArr, i27, i2, i96, zzbpVar);
                                                zzdkVar.add(zzbpVar4.zzc);
                                                while (iZzg < i42) {
                                                    int iZzh15 = zzbq.zzh(bArr4, iZzg, zzbpVar4);
                                                    if (i28 == zzbpVar4.zza) {
                                                        iZzg = zzbq.zzc(zzevVarZzv, bArr, iZzh15, i2, i96, zzbpVar);
                                                        zzdkVar.add(zzbpVar4.zzc);
                                                    }
                                                }
                                            }
                                            if (iZzg == i27) {
                                            }
                                            break;
                                    }
                                } else {
                                    zzbpVar6 = zzbpVar9;
                                    unsafe2 = unsafe7;
                                    i36 = i75;
                                    i37 = i74;
                                    if (iZzr != 50) {
                                        obj2 = obj;
                                        Unsafe unsafe9 = zzb;
                                        long j3 = iArr[i36 + 2] & 1048575;
                                        switch (iZzr) {
                                            case 51:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 1) {
                                                    iZzh2 = i40 + 8;
                                                    unsafe9.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(zzbq.zzn(bArr2, i40))));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                } else {
                                                    iZzh2 = i40;
                                                }
                                                if (iZzh2 == i40) {
                                                    i4 = i3;
                                                    i7 = iZzh2;
                                                    i44 = i39;
                                                    break;
                                                } else {
                                                    i42 = i2;
                                                    i43 = i3;
                                                    zzbpVar8 = zzbpVar2;
                                                    bArr4 = bArr2;
                                                    i49 = i9;
                                                    i44 = 0;
                                                    i45 = i39;
                                                    i47 = i8;
                                                    unsafe6 = unsafe2;
                                                    int i97 = iZzh2;
                                                    i48 = i10;
                                                    iZzg = i97;
                                                }
                                            case 52:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 5) {
                                                    iZzh2 = i40 + 4;
                                                    unsafe9.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(zzbq.zzb(bArr2, i40))));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                }
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 0) {
                                                    iZzk = zzbq.zzk(bArr2, i40, zzbpVar2);
                                                    unsafe9.putObject(obj2, j, Long.valueOf(zzbpVar2.zzb));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                    iZzh2 = iZzk;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 0) {
                                                    iZzh2 = zzbq.zzh(bArr2, i40, zzbpVar2);
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(zzbpVar2.zza));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                }
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 1) {
                                                    iZzh2 = i40 + 8;
                                                    unsafe9.putObject(obj2, j, Long.valueOf(zzbq.zzn(bArr2, i40)));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                }
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 5) {
                                                    iZzh2 = i40 + 4;
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(zzbq.zzb(bArr2, i40)));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                }
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 58:
                                                i39 = i36;
                                                i10 = i51;
                                                i41 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 0) {
                                                    iZzk = zzbq.zzk(bArr2, i40, zzbpVar2);
                                                    i46 = i41;
                                                    unsafe9.putObject(obj2, j, Boolean.valueOf(zzbpVar2.zzb != 0));
                                                    unsafe9.putInt(obj2, j3, i10);
                                                    iZzh2 = iZzk;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                i46 = i41;
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 59:
                                                i39 = i36;
                                                i10 = i51;
                                                i41 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                if (i52 == 2) {
                                                    iZzh2 = zzbq.zzh(bArr2, i40, zzbpVar2);
                                                    int i98 = zzbpVar2.zza;
                                                    if (i98 == 0) {
                                                        unsafe9.putObject(obj2, j, "");
                                                    } else {
                                                        int i99 = iZzh2 + i98;
                                                        if ((i53 & 536870912) != 0 && !zzgb.zze(bArr2, iZzh2, i99)) {
                                                            throw zzdn.zzc();
                                                        }
                                                        unsafe9.putObject(obj2, j, new String(bArr2, iZzh2, i98, zzdl.zzb));
                                                        iZzh2 = i99;
                                                    }
                                                    unsafe9.putInt(obj2, j3, i10);
                                                    i46 = i41;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                i46 = i41;
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 60:
                                                bArr3 = bArr;
                                                zzbpVar7 = zzbpVar;
                                                if (i52 == 2) {
                                                    Object objZzy = zzenVar.zzy(obj2, i51, i36);
                                                    i40 = i76;
                                                    int iZzm = zzbq.zzm(objZzy, zzenVar.zzv(i36), bArr, i76, i2, zzbpVar);
                                                    zzenVar.zzG(obj2, i51, i36, objZzy);
                                                    iZzh2 = iZzm;
                                                    bArr2 = bArr3;
                                                    i39 = i36;
                                                    i10 = i51;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    if (iZzh2 == i40) {
                                                    }
                                                } else {
                                                    i40 = i76;
                                                    i39 = i36;
                                                    i10 = i51;
                                                    bArr2 = bArr3;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    iZzh2 = i40;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                bArr3 = bArr;
                                                zzbpVar7 = zzbpVar;
                                                if (i52 == 2) {
                                                    iZzh2 = zzbq.zza(bArr3, i76, zzbpVar7);
                                                    unsafe9.putObject(obj2, j, zzbpVar7.zzc);
                                                    unsafe9.putInt(obj2, j3, i51);
                                                    i39 = i36;
                                                    i10 = i51;
                                                    i40 = i76;
                                                    bArr2 = bArr3;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                i39 = i36;
                                                i10 = i51;
                                                i40 = i76;
                                                bArr2 = bArr3;
                                                zzbpVar2 = zzbpVar7;
                                                i46 = i37;
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 63:
                                                bArr3 = bArr;
                                                zzbpVar7 = zzbpVar;
                                                if (i52 == 0) {
                                                    int iZzh16 = zzbq.zzh(bArr3, i76, zzbpVar7);
                                                    int i100 = zzbpVar7.zza;
                                                    zzdh zzdhVarZzu3 = zzenVar.zzu(i36);
                                                    if (zzdhVarZzu3 == null || zzdhVarZzu3.zza(i100)) {
                                                        unsafe9.putObject(obj2, j, Integer.valueOf(i100));
                                                        unsafe9.putInt(obj2, j3, i51);
                                                    } else {
                                                        zzd(obj).zzj(i37, Long.valueOf(i100));
                                                    }
                                                    iZzh2 = iZzh16;
                                                    i39 = i36;
                                                    i10 = i51;
                                                    i40 = i76;
                                                    bArr2 = bArr3;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                i39 = i36;
                                                i10 = i51;
                                                i40 = i76;
                                                bArr2 = bArr3;
                                                zzbpVar2 = zzbpVar7;
                                                i46 = i37;
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 66:
                                                bArr3 = bArr;
                                                zzbpVar7 = zzbpVar;
                                                if (i52 == 0) {
                                                    iZzh2 = zzbq.zzh(bArr3, i76, zzbpVar7);
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(zzcg.zzb(zzbpVar7.zza)));
                                                    unsafe9.putInt(obj2, j3, i51);
                                                    i39 = i36;
                                                    i10 = i51;
                                                    i40 = i76;
                                                    bArr2 = bArr3;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                i39 = i36;
                                                i10 = i51;
                                                i40 = i76;
                                                bArr2 = bArr3;
                                                zzbpVar2 = zzbpVar7;
                                                i46 = i37;
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                            case 67:
                                                zzbpVar7 = zzbpVar;
                                                if (i52 == 0) {
                                                    bArr3 = bArr;
                                                    iZzh2 = zzbq.zzk(bArr3, i76, zzbpVar7);
                                                    unsafe9.putObject(obj2, j, Long.valueOf(zzcg.zzc(zzbpVar7.zzb)));
                                                    unsafe9.putInt(obj2, j3, i51);
                                                    i39 = i36;
                                                    i10 = i51;
                                                    i40 = i76;
                                                    bArr2 = bArr3;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    if (iZzh2 == i40) {
                                                    }
                                                } else {
                                                    i39 = i36;
                                                    i10 = i51;
                                                    i40 = i76;
                                                    bArr2 = bArr;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    iZzh2 = i40;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (i52 == 3) {
                                                    Object objZzy2 = zzenVar.zzy(obj2, i51, i36);
                                                    zzbpVar7 = zzbpVar;
                                                    int iZzl2 = zzbq.zzl(objZzy2, zzenVar.zzv(i36), bArr, i76, i2, (i37 & (-8)) | 4, zzbpVar);
                                                    zzenVar.zzG(obj2, i51, i36, objZzy2);
                                                    i39 = i36;
                                                    i10 = i51;
                                                    i40 = i76;
                                                    iZzh2 = iZzl2;
                                                    bArr2 = bArr;
                                                    zzbpVar2 = zzbpVar7;
                                                    i46 = i37;
                                                    if (iZzh2 == i40) {
                                                    }
                                                }
                                                break;
                                            default:
                                                i39 = i36;
                                                i10 = i51;
                                                i46 = i37;
                                                i40 = i76;
                                                bArr2 = bArr;
                                                zzbpVar2 = zzbpVar;
                                                iZzh2 = i40;
                                                if (iZzh2 == i40) {
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i52 == 2) {
                                            Unsafe unsafe10 = zzb;
                                            Object objZzw = zzenVar.zzw(i36);
                                            Object object = unsafe10.getObject(obj, j);
                                            if (!((zzee) object).zze()) {
                                                zzee zzeeVarZzb = zzee.zza().zzb();
                                                zzef.zza(zzeeVarZzb, object);
                                                unsafe10.putObject(obj, j, zzeeVarZzb);
                                            }
                                            throw null;
                                        }
                                        i38 = i76;
                                        obj2 = obj;
                                        i4 = i3;
                                        i44 = i36;
                                        i10 = i51;
                                        i46 = i37;
                                        i7 = i38;
                                        zzbpVar2 = zzbpVar6;
                                    }
                                }
                                if (i46 != i4) {
                                }
                                if (zzenVar.zzh) {
                                }
                            } else if (i52 == 2) {
                                zzdk zzdkVarZzd2 = (zzdk) unsafe7.getObject(obj2, j);
                                if (!zzdkVarZzd2.zzc()) {
                                    int size3 = zzdkVarZzd2.size();
                                    zzdkVarZzd2 = zzdkVarZzd2.zzd(size3 != 0 ? size3 + size3 : 10);
                                    unsafe7.putObject(obj2, j, zzdkVarZzd2);
                                }
                                int iZze2 = zzbq.zze(zzenVar.zzv(i75), i74, bArr, i76, i2, zzdkVarZzd2, zzbpVar);
                                i43 = i3;
                                zzbpVar8 = zzbpVar9;
                                i42 = i42;
                                i48 = i51;
                                unsafe6 = unsafe7;
                                i45 = i75;
                                iZzg = iZze2;
                                i49 = i9;
                                i44 = 0;
                                i46 = i74;
                                i47 = i8;
                            } else {
                                unsafe2 = unsafe7;
                                i37 = i74;
                                zzbpVar6 = zzbpVar9;
                                i36 = i75;
                                i38 = i76;
                                i4 = i3;
                                i44 = i36;
                                i10 = i51;
                                i46 = i37;
                                i7 = i38;
                                zzbpVar2 = zzbpVar6;
                            }
                        }
                    }
                    if (i46 != i4) {
                    }
                    if (zzenVar.zzh) {
                    }
                } else {
                    iZzq = zzenVar.zzq(i51, i44);
                }
                i6 = iZzq;
                i5 = -1;
                if (i6 != i5) {
                }
                if (i46 != i4) {
                }
                if (zzenVar.zzh) {
                }
            } else {
                i4 = i43;
                unsafe = unsafe6;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final Object zze() {
        return ((zzdd) this.zzg).zzj();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    @Override // com.google.android.gms.internal.play_billing.zzev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzdd) {
                zzdd zzddVar = (zzdd) obj;
                zzddVar.zzu(Integer.MAX_VALUE);
                zzddVar.zza = 0;
                zzddVar.zzs();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzs = zzs(i);
                int i2 = 1048575 & iZzs;
                int iZzr = zzr(iZzs);
                long j = i2;
                if (iZzr != 9) {
                    if (iZzr != 60 && iZzr != 68) {
                        switch (iZzr) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzl.zza(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzee) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzM(obj, this.zzc[i], i)) {
                        zzv(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzI(obj, i)) {
                    zzv(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzg(obj);
            if (this.zzh) {
                this.zzn.zzb(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzs = zzs(i);
            int i2 = 1048575 & iZzs;
            int[] iArr = this.zzc;
            int iZzr = zzr(iZzs);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i)) {
                        zzfw.zzo(obj, j, zzfw.zza(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzI(obj2, i)) {
                        zzfw.zzp(obj, j, zzfw.zzb(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzI(obj2, i)) {
                        zzfw.zzr(obj, j, zzfw.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzI(obj2, i)) {
                        zzfw.zzr(obj, j, zzfw.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzI(obj2, i)) {
                        zzfw.zzq(obj, j, zzfw.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzI(obj2, i)) {
                        zzfw.zzr(obj, j, zzfw.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzI(obj2, i)) {
                        zzfw.zzq(obj, j, zzfw.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzI(obj2, i)) {
                        zzfw.zzm(obj, j, zzfw.zzw(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzI(obj2, i)) {
                        zzfw.zzs(obj, j, zzfw.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (zzI(obj2, i)) {
                        zzfw.zzs(obj, j, zzfw.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzI(obj2, i)) {
                        zzfw.zzq(obj, j, zzfw.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzI(obj2, i)) {
                        zzfw.zzq(obj, j, zzfw.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzI(obj2, i)) {
                        zzfw.zzq(obj, j, zzfw.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzI(obj2, i)) {
                        zzfw.zzr(obj, j, zzfw.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzI(obj2, i)) {
                        zzfw.zzq(obj, j, zzfw.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzI(obj2, i)) {
                        zzfw.zzr(obj, j, zzfw.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzB(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzl.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i4 = zzex.zza;
                    zzfw.zzs(obj, j, zzef.zza(zzfw.zzf(obj, j), zzfw.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzM(obj2, i3, i)) {
                        zzfw.zzs(obj, j, zzfw.zzf(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzC(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i3, i)) {
                        zzfw.zzs(obj, j, zzfw.zzf(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzC(obj, obj2, i);
                    break;
            }
        }
        zzex.zzp(this.zzm, obj, obj2);
        if (this.zzh) {
            this.zzn.zza(obj2);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzbp zzbpVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzbpVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final void zzi(Object obj, zzge zzgeVar) throws IOException {
        int i;
        int i2;
        int i3;
        if (this.zzh) {
            this.zzn.zza(obj);
            throw null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzs = zzs(i7);
            int[] iArr2 = this.zzc;
            int iZzr = zzr(iZzs);
            int i8 = iArr2[i7];
            if (iZzr <= 17) {
                int i9 = iArr2[i7 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i9 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = iZzs & i4;
            switch (iZzr) {
                case 0:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzf(i8, zzfw.zza(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzo(i8, zzfw.zzb(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzt(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzJ(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzr(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzm(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzk(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzb(i8, zzfw.zzw(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzO(i8, unsafe.getObject(obj, j), zzgeVar);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzv(i8, unsafe.getObject(obj, j), zzv(i7));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzd(i8, (zzcc) unsafe.getObject(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzH(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzi(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzw(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzy(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzA(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzC(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzJ(obj, i7, i, i2, i3)) {
                        zzgeVar.zzq(i8, unsafe.getObject(obj, j), zzv(i7));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzex.zzs(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 19:
                    zzex.zzw(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 20:
                    zzex.zzy(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 21:
                    zzex.zzE(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 22:
                    zzex.zzx(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 23:
                    zzex.zzv(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 24:
                    zzex.zzu(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 25:
                    zzex.zzr(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 26:
                    int i11 = this.zzc[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzex.zza;
                    if (list != null && !list.isEmpty()) {
                        zzgeVar.zzG(i11, list);
                        break;
                    } else {
                        break;
                    }
                case 27:
                    int i13 = this.zzc[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzev zzevVarZzv = zzv(i7);
                    int i14 = zzex.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzcl) zzgeVar).zzv(i13, list2.get(i15), zzevVarZzv);
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 28:
                    int i16 = this.zzc[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zzex.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzgeVar.zze(i16, list3);
                        break;
                    } else {
                        break;
                    }
                    break;
                case 29:
                    zzex.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 30:
                    zzex.zzt(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 31:
                    zzex.zzz(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 32:
                    zzex.zzA(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 33:
                    zzex.zzB(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 34:
                    zzex.zzC(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, false);
                    break;
                case 35:
                    zzex.zzs(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 36:
                    zzex.zzw(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 37:
                    zzex.zzy(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 38:
                    zzex.zzE(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 39:
                    zzex.zzx(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 40:
                    zzex.zzv(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 41:
                    zzex.zzu(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 42:
                    zzex.zzr(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 43:
                    zzex.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 44:
                    zzex.zzt(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 45:
                    zzex.zzz(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 46:
                    zzex.zzA(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 47:
                    zzex.zzB(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 48:
                    zzex.zzC(this.zzc[i7], (List) unsafe.getObject(obj, j), zzgeVar, true);
                    break;
                case 49:
                    int i18 = this.zzc[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzev zzevVarZzv2 = zzv(i7);
                    int i19 = zzex.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzcl) zzgeVar).zzq(i18, list4.get(i20), zzevVarZzv2);
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzf(i8, zzm(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzo(i8, zzn(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzt(i8, zzt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzJ(i8, zzt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzr(i8, zzo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzm(i8, zzt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzk(i8, zzo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzb(i8, zzN(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzM(obj, i8, i7)) {
                        zzO(i8, unsafe.getObject(obj, j), zzgeVar);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzv(i8, unsafe.getObject(obj, j), zzv(i7));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzd(i8, (zzcc) unsafe.getObject(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzH(i8, zzo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzi(i8, zzo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzw(i8, zzo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzy(i8, zzt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzA(i8, zzo(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzC(i8, zzt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzM(obj, i8, i7)) {
                        zzgeVar.zzq(i8, unsafe.getObject(obj, j), zzv(i7));
                        break;
                    } else {
                        break;
                    }
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            i4 = 1048575;
        }
        zzfm zzfmVar = this.zzm;
        zzfmVar.zzi(zzfmVar.zzd(obj), zzgeVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzF;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzs = zzs(i);
            long j = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzfw.zza(obj, j)) != Double.doubleToLongBits(zzfw.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzfw.zzb(obj, j)) != Float.floatToIntBits(zzfw.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzfw.zzd(obj, j) != zzfw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzfw.zzd(obj, j) != zzfw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzfw.zzc(obj, j) != zzfw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzfw.zzd(obj, j) != zzfw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzfw.zzc(obj, j) != zzfw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzfw.zzw(obj, j) != zzfw.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzfw.zzc(obj, j) != zzfw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzfw.zzc(obj, j) != zzfw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzfw.zzc(obj, j) != zzfw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzfw.zzd(obj, j) != zzfw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzfw.zzc(obj, j) != zzfw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzfw.zzd(obj, j) != zzfw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzF = zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzp = zzp(i) & 1048575;
                    if (zzfw.zzc(obj, jZzp) != zzfw.zzc(obj2, jZzp) || !zzex.zzF(zzfw.zzf(obj, j), zzfw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!this.zzm.zzd(obj).equals(this.zzm.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzn.zza(obj);
        this.zzn.zza(obj2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    @Override // com.google.android.gms.internal.play_billing.zzev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i6 = iArr[i4];
            int i7 = iArr2[i6];
            int iZzs = zzs(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = zzb.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                i = i5;
                i2 = i3;
            }
            if ((268435456 & iZzs) != 0 && !zzJ(obj, i6, i, i2, i10)) {
                return false;
            }
            int iZzr = zzr(iZzs);
            if (iZzr == 9 || iZzr == 17) {
                if (zzJ(obj, i6, i, i2, i10) && !zzK(obj, iZzs, zzv(i6))) {
                    return false;
                }
            } else if (iZzr == 27) {
                List list = (List) zzfw.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzev zzevVarZzv = zzv(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzevVarZzv.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iZzr == 60 || iZzr == 68) {
                if (zzM(obj, i7, i6) && !zzK(obj, iZzs, zzv(i6))) {
                    return false;
                }
            } else if (iZzr != 49) {
                if (iZzr == 50 && !((zzee) zzfw.zzf(obj, iZzs & 1048575)).isEmpty()) {
                    throw null;
                }
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzn.zza(obj);
        throw null;
    }
}
