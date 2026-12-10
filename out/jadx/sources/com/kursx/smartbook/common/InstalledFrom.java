package com.kursx.smartbook.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.p346my.target.common.StoreType;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/common/InstalledFrom;", "Lkotlin/Function0;", "Lcom/kursx/smartbook/common/InstalledFrom$Store;", "Store", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface InstalledFrom extends Function0<Store> {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/common/InstalledFrom$Store;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Store {
        Google(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE),
        Huawei("huawei"),
        Rustore(StoreType.RU_STORE),
        Xiaomi("xiaomi"),
        Apk("apk");


        /* JADX INFO: renamed from: j */
        private static final /* synthetic */ EnumEntries f107083j = EnumEntriesKt.m151454a(m101046a());

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        Store(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: b */
        public static EnumEntries m101047b() {
            return f107083j;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }
}
