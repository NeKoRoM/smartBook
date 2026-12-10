package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.c3 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001:\u0004\u0005\u0006\u0007\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/c3;", "", "Lcom/ironsource/j3;", "analytics", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13347c3 {

    /* JADX INFO: renamed from: com.ironsource.c3$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/c3$a;", "", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.ironsource.c3$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007J#\u0010\r\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0007¢\u0006\u0004\b\r\u0010\u0007J#\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u0007J\b\u0010\f\u001a\u00020\u0005H\u0007J#\u0010\f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\u0007J#\u0010\u000f\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0007J#\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H\u0007¢\u0006\u0004\b\u0010\u0010\u0007J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/c3$a$a;", "", "", "Lcom/ironsource/g3;", "entity", "Lcom/ironsource/c3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([Lcom/ironsource/g3;)Lcom/ironsource/c3;", "Lcom/ironsource/f3$j;", "errorCode", "Lcom/ironsource/f3$k;", "errorReason", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "e", "c", "", "instanceReady", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93805a() {
                return new b(406, new ArrayList());
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93806a(@NotNull C13465f3.ErrorCode errorCode, @NotNull C13465f3.ErrorReason errorReason) {
                Intrinsics.m151744j(errorCode, "errorCode");
                Intrinsics.m151744j(errorReason, "errorReason");
                return new b(403, CollectionsKt.m151048t(errorCode, errorReason));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93807a(boolean instanceReady) {
                return instanceReady ? new b(410, new ArrayList()) : new b(411, new ArrayList());
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93808a(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(407, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: b */
            public final InterfaceC13347c3 m93809b(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(404, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: c */
            public final InterfaceC13347c3 m93810c(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(409, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: d */
            public final InterfaceC13347c3 m93811d(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(401, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: e */
            public final InterfaceC13347c3 m93812e(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(408, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: f */
            public final InterfaceC13347c3 m93813f(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(405, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }
        }

        /* JADX INFO: renamed from: com.ironsource.c3$a$b */
        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/c3$a$b;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "INSTANCE_SHOW", "c", "INSTANCE_SHOW_FAILED", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "INSTANCE_OPENED", "e", "INSTANCE_VISIBLE", "f", "INSTANCE_CLICKED", "g", "INSTANCE_CLOSED", "h", "INSTANCE_NOT_FOUND_IN_SHOW", "i", "INSTANCE_REWARDED", "j", "INSTANCE_READY_TRUE", CampaignEx.JSON_KEY_AD_K, "INSTANCE_READY_FALSE", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f99488a = new b();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public static final int INSTANCE_SHOW = 401;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final int INSTANCE_SHOW_FAILED = 403;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public static final int INSTANCE_OPENED = 404;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public static final int INSTANCE_VISIBLE = 405;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public static final int INSTANCE_CLICKED = 406;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public static final int INSTANCE_CLOSED = 407;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public static final int INSTANCE_NOT_FOUND_IN_SHOW = 408;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            public static final int INSTANCE_REWARDED = 409;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            public static final int INSTANCE_READY_TRUE = 410;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            public static final int INSTANCE_READY_FALSE = 411;

            private b() {
            }
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93796a() {
            return INSTANCE.m93805a();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93797a(@NotNull C13465f3.ErrorCode jVar, @NotNull C13465f3.ErrorReason kVar) {
            return INSTANCE.m93806a(jVar, kVar);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93798a(boolean z2) {
            return INSTANCE.m93807a(z2);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93799a(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93808a(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static final InterfaceC13347c3 m93800b(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93809b(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: c */
        public static final InterfaceC13347c3 m93801c(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93810c(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: d */
        public static final InterfaceC13347c3 m93802d(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93811d(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: e */
        public static final InterfaceC13347c3 m93803e(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93812e(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: f */
        public static final InterfaceC13347c3 m93804f(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93813f(interfaceC13502g3Arr);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.c3$b */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/c3$b;", "Lcom/ironsource/c3;", "Lcom/ironsource/j3;", "analytics", "", "a", "", "I", "code", "", "Lcom/ironsource/g3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "arrayList", "<init>", "(ILjava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13347c3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int code;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<InterfaceC13502g3> arrayList;

        public b(int i3, @NotNull List<InterfaceC13502g3> arrayList) {
            Intrinsics.m151744j(arrayList, "arrayList");
            this.code = i3;
            this.arrayList = arrayList;
        }

        @Override // com.json.InterfaceC13347c3
        /* JADX INFO: renamed from: a */
        public void mo93795a(@NotNull InterfaceC13612j3 analytics) {
            Intrinsics.m151744j(analytics, "analytics");
            analytics.mo93623a(this.code, this.arrayList);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.c3$c */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/c3$c;", "", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.ironsource.c3$c$a, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\nH\u0007J#\u0010\u0003\u001a\u00020\u00022\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000b\"\u00020\u0004H\u0007¢\u0006\u0004\b\u0003\u0010\rJ\b\u0010\u000e\u001a\u00020\u0002H\u0007¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/c3$c$a;", "", "Lcom/ironsource/c3;", "a", "Lcom/ironsource/g3;", IronSourceConstants.EVENTS_DURATION, "Lcom/ironsource/f3$j;", "errorCode", "Lcom/ironsource/f3$k;", "errorReason", "Lcom/ironsource/f3$f;", "", "entity", "([Lcom/ironsource/g3;)Lcom/ironsource/c3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93819a() {
                return new b(b.INSTANCE_LOAD, new ArrayList());
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93820a(@NotNull C13465f3.ErrorCode errorCode, @NotNull C13465f3.ErrorReason errorReason, @NotNull C13465f3.Duration duration) {
                Intrinsics.m151744j(errorCode, "errorCode");
                Intrinsics.m151744j(errorReason, "errorReason");
                Intrinsics.m151744j(duration, "duration");
                return new b(b.INSTANCE_LOAD_FAILED, CollectionsKt.m151048t(errorCode, errorReason, duration));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93821a(@NotNull InterfaceC13502g3 duration) {
                Intrinsics.m151744j(duration, "duration");
                return new b(b.INSTANCE_LOAD_SUCCESS, CollectionsKt.m151048t(duration));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93822a(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(204, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: b */
            public final InterfaceC13347c3 m93823b() {
                return new b(b.INSTANCE_NOT_FOUND_IN_LOAD, new ArrayList());
            }
        }

        /* JADX INFO: renamed from: com.ironsource.c3$c$b */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/c3$c$b;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "INSTANCE_LOAD", "c", "INSTANCE_LOAD_SUCCESS", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "INSTANCE_LOAD_FAILED", "e", "INSTANCE_AUCTION_FAILED", "f", "INSTANCE_AUCTION_SUCCESS", "g", "INSTANCE_NOT_FOUND_IN_LOAD", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f99502a = new b();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public static final int INSTANCE_LOAD = 201;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final int INSTANCE_LOAD_SUCCESS = 202;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public static final int INSTANCE_LOAD_FAILED = 203;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_FAILED = 204;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_SUCCESS = 205;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public static final int INSTANCE_NOT_FOUND_IN_LOAD = 206;

            private b() {
            }
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93814a() {
            return INSTANCE.m93819a();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93815a(@NotNull C13465f3.ErrorCode jVar, @NotNull C13465f3.ErrorReason kVar, @NotNull C13465f3.Duration fVar) {
            return INSTANCE.m93820a(jVar, kVar, fVar);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93816a(@NotNull InterfaceC13502g3 interfaceC13502g3) {
            return INSTANCE.m93821a(interfaceC13502g3);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93817a(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93822a(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static final InterfaceC13347c3 m93818b() {
            return INSTANCE.m93823b();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.c3$d */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/c3$d;", "", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.ironsource.c3$d$a, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0007J#\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\u0003\u0010\u0007J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0007J(\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\b\u0010\u0011\u001a\u00020\u0010H\u0007J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007J#\u0010\u0012\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\u0012\u0010\u0007J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0005H\u0007J\b\u0010\u0012\u001a\u00020\u0002H\u0007¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/c3$d$a;", "", "Lcom/ironsource/c3;", "a", "", "Lcom/ironsource/g3;", "entity", "([Lcom/ironsource/g3;)Lcom/ironsource/c3;", "Lcom/ironsource/f3$f;", IronSourceConstants.EVENTS_DURATION, "Lcom/ironsource/f3$j;", "errorCode", "Lcom/ironsource/f3$k;", "errorReason", "Lcom/ironsource/f3$l;", "loaderState", "Lcom/ironsource/c3$b;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, IronSourceConstants.EVENTS_EXT1, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93833a() {
                return new b(101, new ArrayList());
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93834a(@NotNull C13465f3.Duration duration) {
                Intrinsics.m151744j(duration, "duration");
                return new b(b.INSTANCE_AUCTION_RESPONSE_SUCCESS, CollectionsKt.m151048t(duration));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93835a(@NotNull C13465f3.ErrorCode errorCode, @NotNull C13465f3.ErrorReason errorReason) {
                Intrinsics.m151744j(errorCode, "errorCode");
                Intrinsics.m151744j(errorReason, "errorReason");
                return new b(b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, CollectionsKt.m151048t(errorCode, errorReason));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93836a(@NotNull C13465f3.ErrorCode errorCode, @NotNull C13465f3.ErrorReason errorReason, @NotNull C13465f3.Duration duration, @NotNull C13465f3.Ext1 loaderState) {
                Intrinsics.m151744j(errorCode, "errorCode");
                Intrinsics.m151744j(errorReason, "errorReason");
                Intrinsics.m151744j(duration, "duration");
                Intrinsics.m151744j(loaderState, "loaderState");
                return new b(104, CollectionsKt.m151048t(errorCode, errorReason, duration, loaderState));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93837a(@NotNull InterfaceC13502g3 ext1) {
                Intrinsics.m151744j(ext1, "ext1");
                return new b(b.INSTANCE_AUCTION_RESPONSE_WATERFALL, CollectionsKt.m151048t(ext1));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final InterfaceC13347c3 m93838a(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(102, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: b */
            public final InterfaceC13347c3 m93839b() {
                return new b(b.INSTANCE_DESTROYED, new ArrayList());
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: b */
            public final InterfaceC13347c3 m93840b(@NotNull InterfaceC13502g3... entity) {
                Intrinsics.m151744j(entity, "entity");
                return new b(b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, CollectionsKt.m151048t(Arrays.copyOf(entity, entity.length)));
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: c */
            public final b m93841c() {
                return new b(105, new ArrayList());
            }
        }

        /* JADX INFO: renamed from: com.ironsource.c3$d$b */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/c3$d$b;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "INSTANCE_AUCTION_REQUEST", "c", "INSTANCE_AUCTION_REQUEST_WATERFALL", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "INSTANCE_AUCTION_RESPONSE_SUCCESS", "e", "INSTANCE_AUCTION_FAILED", "f", "INSTANCE_LOAD_WITH_ADM", "g", "INSTANCE_SUCCESSFUL_RECOVERY_ERROR", "h", "INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS", "i", "INSTANCE_AUCTION_RESPONSE_WATERFALL", "j", "INSTANCE_DESTROYED", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f99510a = new b();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_REQUEST = 101;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_REQUEST_WATERFALL = 102;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_RESPONSE_SUCCESS = 103;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_FAILED = 104;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public static final int INSTANCE_LOAD_WITH_ADM = 105;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public static final int INSTANCE_SUCCESSFUL_RECOVERY_ERROR = 109;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public static final int INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS = 110;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            public static final int INSTANCE_AUCTION_RESPONSE_WATERFALL = 111;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            public static final int INSTANCE_DESTROYED = 112;

            private b() {
            }
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93824a() {
            return INSTANCE.m93833a();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93825a(@NotNull C13465f3.Duration fVar) {
            return INSTANCE.m93834a(fVar);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93826a(@NotNull C13465f3.ErrorCode jVar, @NotNull C13465f3.ErrorReason kVar) {
            return INSTANCE.m93835a(jVar, kVar);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93827a(@NotNull C13465f3.ErrorCode jVar, @NotNull C13465f3.ErrorReason kVar, @NotNull C13465f3.Duration fVar, @NotNull C13465f3.Ext1 lVar) {
            return INSTANCE.m93836a(jVar, kVar, fVar, lVar);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93828a(@NotNull InterfaceC13502g3 interfaceC13502g3) {
            return INSTANCE.m93837a(interfaceC13502g3);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final InterfaceC13347c3 m93829a(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93838a(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static final InterfaceC13347c3 m93830b() {
            return INSTANCE.m93839b();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static final InterfaceC13347c3 m93831b(@NotNull InterfaceC13502g3... interfaceC13502g3Arr) {
            return INSTANCE.m93840b(interfaceC13502g3Arr);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: c */
        public static final b m93832c() {
            return INSTANCE.m93841c();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo93795a(@NotNull InterfaceC13612j3 analytics);
}
