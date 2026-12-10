package com.json.mediationsdk.demandOnly;

import android.app.Activity;
import com.json.InterfaceC13645k;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0004\u0007\u0004\u0003\u0006J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&J\b\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h;", "Lcom/ironsource/mediationsdk/demandOnly/q;", "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13757h extends InterfaceC13766q {

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.h$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B#\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h$a;", "Lcom/ironsource/mediationsdk/demandOnly/h;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "instanceId", "adMarkup", "Z", "bidding", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static abstract class a implements InterfaceC13757h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private final String instanceId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final String adMarkup;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean bidding;

        public a(@Nullable String str, @Nullable String str2, boolean z2) {
            this.instanceId = str;
            this.adMarkup = str2;
            this.bidding = z2;
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13766q
        @Nullable
        /* JADX INFO: renamed from: a */
        public abstract IronSourceError mo96323a();

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13757h
        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getAdMarkup() {
            return this.adMarkup;
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13757h
        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getInstanceId() {
            return this.instanceId;
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13757h
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getBidding() {
            return this.bidding;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.h$b */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h$b;", "Lcom/ironsource/mediationsdk/demandOnly/h$a;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Landroid/app/Activity;", "e", "Landroid/app/Activity;", "f", "()Landroid/app/Activity;", "activity", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "g", "()Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "banner", "instanceId", "adMarkup", "", "bidding", "<init>", "(Ljava/lang/String;Landroid/app/Activity;Ljava/lang/String;Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;Ljava/lang/String;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b extends a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final String adFormat;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private final Activity activity;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private final ISDemandOnlyBannerLayout banner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String adFormat, @Nullable Activity activity, @Nullable String str, @Nullable ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, @Nullable String str2, boolean z2) {
            super(str, str2, z2);
            Intrinsics.m151744j(adFormat, "adFormat");
            this.adFormat = adFormat;
            this.activity = activity;
            this.banner = iSDemandOnlyBannerLayout;
        }

        public /* synthetic */ b(String str, Activity activity, String str2, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str3, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, activity, str2, iSDemandOnlyBannerLayout, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? false : z2);
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13757h.a, com.json.mediationsdk.demandOnly.InterfaceC13766q
        @Nullable
        /* JADX INFO: renamed from: a */
        public IronSourceError mo96323a() {
            IronSourceError ironSourceErrorM96379a = new InterfaceC13766q.a(this.adFormat).m96379a(this);
            if (ironSourceErrorM96379a != null) {
                return ironSourceErrorM96379a;
            }
            return null;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Activity getActivity() {
            return this.activity;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final ISDemandOnlyBannerLayout getBanner() {
            return this.banner;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.h$c */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u0004\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0004\u001a\u00020\u0010J\u0006\u0010\u0007\u001a\u00020\u0011R\u0016\u0010\u0003\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h$c;", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "a", "", "instanceId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/app/Activity;", "activity", "defaultActivity", "", "bidding", "adMarkup", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "banner", "Lcom/ironsource/mediationsdk/demandOnly/h$b;", "Lcom/ironsource/mediationsdk/demandOnly/h$d;", "Ljava/lang/String;", "Landroid/app/Activity;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "e", "f", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private String adFormat = "";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private Activity activity;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private String instanceId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean bidding;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private String adMarkup;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private ISDemandOnlyBannerLayout banner;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final b m96326a() {
            return new b(this.adFormat, this.activity, this.instanceId, this.banner, this.adMarkup, this.bidding);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final c m96327a(@Nullable Activity activity) {
            this.activity = activity;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final c m96328a(@Nullable Activity activity, @Nullable Activity defaultActivity) {
            if (activity == null) {
                activity = defaultActivity;
            }
            this.activity = activity;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final c m96329a(@NotNull IronSource.AD_UNIT adFormat) {
            Intrinsics.m151744j(adFormat, "adFormat");
            String string = adFormat.toString();
            Intrinsics.m151743i(string, "adFormat.toString()");
            this.adFormat = string;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final c m96330a(@Nullable ISDemandOnlyBannerLayout banner) {
            this.banner = banner;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final c m96331a(@Nullable String adMarkup) {
            this.adMarkup = adMarkup;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final c m96332a(boolean bidding) {
            this.bidding = bidding;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final c m96333b(@Nullable String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final d m96334b() {
            return new d(this.adFormat, this.activity, this.instanceId, this.adMarkup, this.bidding);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.h$d */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/h$d;", "Lcom/ironsource/mediationsdk/demandOnly/h$a;", "Lcom/ironsource/k;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "Landroid/app/Activity;", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Landroid/app/Activity;", "activity", "instanceId", "adMarkup", "", "bidding", "<init>", "(Ljava/lang/String;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class d extends a implements InterfaceC13645k {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final String adFormat;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private final Activity activity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String adFormat, @Nullable Activity activity, @Nullable String str, @Nullable String str2, boolean z2) {
            super(str, str2, z2);
            Intrinsics.m151744j(adFormat, "adFormat");
            this.adFormat = adFormat;
            this.activity = activity;
        }

        public /* synthetic */ d(String str, Activity activity, String str2, String str3, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, activity, str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? false : z2);
        }

        @Override // com.json.mediationsdk.demandOnly.InterfaceC13757h.a, com.json.mediationsdk.demandOnly.InterfaceC13766q
        @Nullable
        /* JADX INFO: renamed from: a */
        public IronSourceError mo96323a() {
            IronSourceError ironSourceErrorM96380a = new InterfaceC13766q.b(this.adFormat).m96380a(this);
            if (ironSourceErrorM96380a != null) {
                return ironSourceErrorM96380a;
            }
            return null;
        }

        @Override // com.json.InterfaceC13645k
        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public Activity getActivity() {
            return this.activity;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    String getAdMarkup();

    @Nullable
    /* JADX INFO: renamed from: c */
    String getInstanceId();

    /* JADX INFO: renamed from: d */
    boolean getBidding();
}
