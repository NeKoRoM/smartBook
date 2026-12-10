package com.arkivanov.essenty.statekeeper;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.JvmStreamsKt;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u00028\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/SerializationStrategy;", "strategy", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)[B", "Lkotlinx/serialization/DeserializationStrategy;", "a", "([BLkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class Utils_javaKt {
    /* JADX INFO: renamed from: a */
    public static final Object m55191a(byte[] bArr, DeserializationStrategy strategy) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(strategy, "strategy");
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
        try {
            zipInputStream.getNextEntry();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipInputStream, Segment.SIZE);
            try {
                Object objM160477a = JvmStreamsKt.m160477a(UtilsKt.m55189a(), strategy, bufferedInputStream);
                CloseableKt.m151481a(bufferedInputStream, null);
                CloseableKt.m151481a(zipInputStream, null);
                return objM160477a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(bufferedInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.m151481a(zipInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m55192b(Object obj, SerializationStrategy strategy) {
        Intrinsics.m151744j(strategy, "strategy");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            try {
                zipOutputStream.setLevel(7);
                zipOutputStream.putNextEntry(new ZipEntry("Entry"));
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(zipOutputStream, Segment.SIZE);
                try {
                    JvmStreamsKt.m160478b(UtilsKt.m55189a(), strategy, obj, bufferedOutputStream);
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(bufferedOutputStream, null);
                    CloseableKt.m151481a(zipOutputStream, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.m151481a(byteArrayOutputStream, null);
                    Intrinsics.m151743i(byteArray, "use(...)");
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(bufferedOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(zipOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                CloseableKt.m151481a(byteArrayOutputStream, th5);
                throw th6;
            }
        }
    }
}
