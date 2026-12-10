package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellSignalStrengthLte;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.DoNotInline;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ek */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0006¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/metrica/impl/ob/ek;", "", "Landroid/telephony/CellSignalStrengthLte;", "cellSignalStrengthLte", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/telephony/CellSignalStrengthLte;)I", "c", "a", "<init>", "()V", "mobmetricalib_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
@TargetApi(26)
@DoNotInline
public final class C20624ek {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C20624ek f147330a = new C20624ek();

    private C20624ek() {
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final int m132039a(@NotNull CellSignalStrengthLte cellSignalStrengthLte) {
        return cellSignalStrengthLte.getCqi();
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final int m132040b(@NotNull CellSignalStrengthLte cellSignalStrengthLte) {
        return cellSignalStrengthLte.getRsrq();
    }

    @JvmStatic
    /* JADX INFO: renamed from: c */
    public static final int m132041c(@NotNull CellSignalStrengthLte cellSignalStrengthLte) {
        return cellSignalStrengthLte.getRssnr();
    }
}
