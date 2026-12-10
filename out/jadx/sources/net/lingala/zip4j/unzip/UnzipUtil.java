package net.lingala.zip4j.unzip;

import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.File;
import java.util.TimeZone;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes8.dex */
public class UnzipUtil {

    /* JADX INFO: renamed from: a */
    private static TimeZone f183771a = TimeZone.getDefault();

    /* JADX INFO: renamed from: a */
    public static void m161525a(FileHeader fileHeader, File file, UnzipParameters unzipParameters) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("cannot set file properties: file header is null");
        }
        if (file == null) {
            throw new ZipException("cannot set file properties: output file is null");
        }
        if (!Zip4jUtil.m161559b(file)) {
            throw new ZipException("cannot set file properties: file doesnot exist");
        }
        if (unzipParameters == null || !unzipParameters.m161407c()) {
            m161527c(fileHeader, file);
        }
        if (unzipParameters == null) {
            m161526b(fileHeader, file, true, true, true, true);
        } else if (unzipParameters.m161405a()) {
            m161526b(fileHeader, file, false, false, false, false);
        } else {
            m161526b(fileHeader, file, !unzipParameters.m161409e(), !unzipParameters.m161408d(), !unzipParameters.m161406b(), !unzipParameters.m161410f());
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m161526b(FileHeader fileHeader, File file, boolean z2, boolean z3, boolean z4, boolean z5) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("invalid file header. cannot set file attributes");
        }
        byte[] bArrM161346i = fileHeader.m161346i();
        if (bArrM161346i == null) {
            return;
        }
        byte b3 = bArrM161346i[0];
        if (b3 == 1) {
            if (z2) {
                Zip4jUtil.m161556C(file);
                return;
            }
            return;
        }
        if (b3 != 2) {
            if (b3 == 3) {
                if (z2) {
                    Zip4jUtil.m161556C(file);
                }
                if (z3) {
                    Zip4jUtil.m161555B(file);
                    return;
                }
                return;
            }
            if (b3 != 18) {
                if (b3 == 38) {
                    if (z2) {
                        Zip4jUtil.m161556C(file);
                    }
                    if (z3) {
                        Zip4jUtil.m161555B(file);
                    }
                    if (z5) {
                        Zip4jUtil.m161557D(file);
                        return;
                    }
                    return;
                }
                if (b3 != 48) {
                    if (b3 != 50) {
                        switch (b3) {
                            case 32:
                                break;
                            case 33:
                                if (z4) {
                                    Zip4jUtil.m161554A(file);
                                }
                                if (z2) {
                                    Zip4jUtil.m161556C(file);
                                    return;
                                }
                                return;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                break;
                            case C24020c9.f164483J /* 35 */:
                                if (z4) {
                                    Zip4jUtil.m161554A(file);
                                }
                                if (z2) {
                                    Zip4jUtil.m161556C(file);
                                }
                                if (z3) {
                                    Zip4jUtil.m161555B(file);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    }
                    if (z4) {
                        Zip4jUtil.m161554A(file);
                    }
                    if (z3) {
                        Zip4jUtil.m161555B(file);
                        return;
                    }
                    return;
                }
                if (z4) {
                    Zip4jUtil.m161554A(file);
                    return;
                }
                return;
            }
        }
        if (z3) {
            Zip4jUtil.m161555B(file);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m161527c(FileHeader fileHeader, File file) {
        if (fileHeader.m161352o() > 0 && file.exists()) {
            file.setLastModified(Zip4jUtil.m161578u(f183771a, Zip4jUtil.m161566i(fileHeader.m161352o())));
        }
    }
}
