package com.google.android.gms.internal.mlkit_translate;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class zzbd extends zzbh {
    public static final /* synthetic */ int zza = 0;
    private static final zzbb zzc;

    static {
        zzbb zzbbVar;
        Set setSupportedFileAttributeViews = FileSystems.getDefault().supportedFileAttributeViews();
        if (setSupportedFileAttributeViews.contains("posix")) {
            zzc = new zzbb() { // from class: com.google.android.gms.internal.mlkit_translate.zzaw
                @Override // com.google.android.gms.internal.mlkit_translate.zzbb
                public final FileAttribute zza() {
                    int i3 = zzbd.zza;
                    return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------"));
                }
            };
            return;
        }
        if (!setSupportedFileAttributeViews.contains("acl")) {
            zzc = new zzbb() { // from class: com.google.android.gms.internal.mlkit_translate.zzax
                @Override // com.google.android.gms.internal.mlkit_translate.zzbb
                public final FileAttribute zza() throws IOException {
                    throw new IOException("unrecognized FileSystem type ".concat(String.valueOf(FileSystems.getDefault())));
                }
            };
            return;
        }
        try {
            UserPrincipalLookupService userPrincipalLookupService = FileSystems.getDefault().getUserPrincipalLookupService();
            String strZza = zzh.USER_NAME.zza();
            Objects.requireNonNull(strZza);
            try {
                Class<?> cls = Class.forName("java.lang.ProcessHandle");
                Class<?> cls2 = Class.forName("java.lang.ProcessHandle$Info");
                Class<?> cls3 = Class.forName("java.util.Optional");
                Method method = cls.getMethod("current", null);
                Method method2 = cls.getMethod("info", null);
                Object objInvoke = cls3.getMethod("orElse", Object.class).invoke(cls2.getMethod("user", null).invoke(method2.invoke(method.invoke(null, null), null), null), strZza);
                Objects.requireNonNull(objInvoke);
                strZza = (String) objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException unused) {
            } catch (InvocationTargetException e3) {
                Throwable cause = e3.getCause();
                int i3 = zzj.zza;
                if (cause == null) {
                    throw null;
                }
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
            }
            final zzba zzbaVar = new zzba(zzt.zzi(AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(userPrincipalLookupService.lookupPrincipalByName(strZza)).setPermissions((Set<AclEntryPermission>) EnumSet.allOf(AbstractC10373g.m74694a())).setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT).build()));
            zzbbVar = new zzbb() { // from class: com.google.android.gms.internal.mlkit_translate.zzay
                @Override // com.google.android.gms.internal.mlkit_translate.zzbb
                public final FileAttribute zza() {
                    int i4 = zzbd.zza;
                    return zzbaVar;
                }
            };
        } catch (IOException e4) {
            zzbbVar = new zzbb() { // from class: com.google.android.gms.internal.mlkit_translate.zzaz
                @Override // com.google.android.gms.internal.mlkit_translate.zzbb
                public final FileAttribute zza() throws IOException {
                    throw new IOException("Could not find user", e4);
                }
            };
        }
        zzc = zzbbVar;
    }

    private zzbd() {
        throw null;
    }

    /* synthetic */ zzbd(zzbc zzbcVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzbh
    final File zza() {
        try {
            return Files.createTempDirectory(Paths.get(zzh.JAVA_IO_TMPDIR.zza(), new String[0]), null, zzc.zza()).toFile();
        } catch (IOException e3) {
            throw new IllegalStateException("Failed to create directory", e3);
        }
    }
}
