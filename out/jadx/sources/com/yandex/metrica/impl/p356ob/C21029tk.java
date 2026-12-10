package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityWcdma;
import com.google.api.Service;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.DoNotInline;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tk */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\n"}, m150671d2 = {"Lcom/yandex/metrica/impl/ob/tk;", "Lcom/yandex/metrica/impl/ob/nk;", "Landroid/telephony/CellIdentityWcdma;", "cellIdentity", "", "a", "(Landroid/telephony/CellIdentityWcdma;)Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mobmetricalib_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
@TargetApi(Service.MONITORING_FIELD_NUMBER)
@DoNotInline
public final class C21029tk implements InterfaceC20867nk<CellIdentityWcdma> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20867nk
    @Nullable
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Integer mo132687b(@NotNull CellIdentityWcdma cellIdentity) {
        return C20711i.m132256b(cellIdentity.getMccString());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20867nk
    @Nullable
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Integer mo132686a(@NotNull CellIdentityWcdma cellIdentity) {
        return C20711i.m132256b(cellIdentity.getMncString());
    }
}
