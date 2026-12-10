package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.model.Word;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public final class zzfqr {
    public static boolean zza(int i3) {
        int i4 = i3 - 1;
        return i4 == 2 || i4 == 4 || i4 == 5 || i4 == 6 || i4 == 7;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x012e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0131  */
    /* JADX WARN: Code duplicated, block: B:83:0x0134  */
    /* JADX WARN: Code duplicated, block: B:84:0x0137  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    public static final int zzb(Context context, zzfpp zzfppVar) {
        int i3;
        String str;
        String strZzc;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new zzgcf(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                zzfppVar.zzb(5017, "No .so");
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                zzd(bArr, null, context, zzfppVar);
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s2 = ByteBuffer.wrap(bArr2).getShort();
                                if (s2 == 3) {
                                    fileInputStream.close();
                                    i3 = 5;
                                } else if (s2 == 40) {
                                    fileInputStream.close();
                                    i3 = 3;
                                } else if (s2 == 62) {
                                    fileInputStream.close();
                                    i3 = 7;
                                } else if (s2 == 183) {
                                    fileInputStream.close();
                                    i3 = 6;
                                } else if (s2 != 243) {
                                    zzd(bArr, null, context, zzfppVar);
                                } else {
                                    fileInputStream.close();
                                    i3 = 8;
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    zzd(null, e3.toString(), context, zzfppVar);
                }
                i3 = 1;
            }
            if (i3 == 1000) {
                strZzc = zzc(context, zzfppVar);
                if (TextUtils.isEmpty(strZzc)) {
                    zzd(null, "Empty dev arch", context, zzfppVar);
                } else if (!strZzc.equalsIgnoreCase("i686") || strZzc.equalsIgnoreCase("x86")) {
                    i3 = 5;
                } else if (strZzc.equalsIgnoreCase("x86_64")) {
                    i3 = 7;
                } else if (strZzc.equalsIgnoreCase("arm64-v8a")) {
                    i3 = 6;
                } else if (strZzc.equalsIgnoreCase("armeabi-v7a") || strZzc.equalsIgnoreCase("armv71")) {
                    i3 = 3;
                } else if (strZzc.equalsIgnoreCase("riscv64")) {
                    i3 = 8;
                } else {
                    zzd(null, strZzc, context, zzfppVar);
                }
                i3 = 1;
            }
            if (i3 != 1) {
                str = "UNSUPPORTED";
            } else if (i3 != 3) {
                str = "ARM7";
            } else if (i3 != 5) {
                str = "X86";
            } else if (i3 != 6) {
                str = "ARM64";
            } else if (i3 != 7) {
                str = "X86_64";
            } else if (i3 != 8) {
                str = "null";
            } else {
                str = "RISCV64";
            }
            zzfppVar.zzb(5018, str);
            return i3;
        }
        zzfppVar.zzb(5017, "No lib/");
        i3 = 1000;
        if (i3 == 1000) {
            strZzc = zzc(context, zzfppVar);
            if (TextUtils.isEmpty(strZzc)) {
                zzd(null, "Empty dev arch", context, zzfppVar);
            } else if (strZzc.equalsIgnoreCase("i686")) {
                i3 = 5;
            } else {
                i3 = 5;
            }
            i3 = 1;
        }
        if (i3 != 1) {
            str = "UNSUPPORTED";
        } else if (i3 != 3) {
            str = "ARM7";
        } else if (i3 != 5) {
            str = "X86";
        } else if (i3 != 6) {
            str = "ARM64";
        } else if (i3 != 7) {
            str = "X86_64";
        } else if (i3 != 8) {
            str = "null";
        } else {
            str = "RISCV64";
        }
        zzfppVar.zzb(5018, str);
        return i3;
    }

    private static final String zzc(Context context, zzfpp zzfppVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strZza = zzfxe.OS_ARCH.zza();
        if (!TextUtils.isEmpty(strZza) && hashSet.contains(strZza)) {
            return strZza;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e3) {
            zzfppVar.zzc(2024, 0L, e3);
        } catch (NoSuchFieldException e4) {
            zzfppVar.zzc(2024, 0L, e4);
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }

    private static final void zzd(byte[] bArr, String str, Context context, zzfpp zzfppVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("os.arch:");
        sb.append(zzfxe.OS_ARCH.zza());
        sb.append(Word.TAGS_SPLITTER);
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(Word.TAGS_SPLITTER);
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(Word.TAGS_SPLITTER);
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(Word.TAGS_SPLITTER);
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(Word.TAGS_SPLITTER);
        }
        zzfppVar.zzb(IronSourceConstants.NT_INSTANCE_UNEXPECTED_LOAD_SUCCESS, sb.toString());
    }
}
