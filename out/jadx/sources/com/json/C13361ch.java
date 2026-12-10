package com.json;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ch */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lcom/ironsource/ch;", "", "<init>", "()V", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13361ch {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.ironsource.ch$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/ch$a;", "", "Landroid/content/Context;", "context", "Lorg/json/JSONObject;", "a", "Lcom/ironsource/cr;", "c", "Lcom/ironsource/x7;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final JSONObject m93967a(Context context) {
            try {
                return new JSONObject(IronSourceUtils.getLastResponse(context));
            } catch (JSONException unused) {
                return new JSONObject();
            }
        }

        @JvmStatic
        /* JADX INFO: renamed from: b */
        public final boolean m93968b(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            CachedResponse cachedResponseM93970d = m93970d(context);
            return cachedResponseM93970d.m98922d().length() > 0 && cachedResponseM93970d.m98923e().length() > 0;
        }

        @JvmStatic
        @Nullable
        /* JADX INFO: renamed from: c */
        public final C13371cr m93969c(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            CachedResponse cachedResponseM93970d = m93970d(context);
            if (cachedResponseM93970d.m98922d().length() <= 0 || cachedResponseM93970d.m98923e().length() <= 0) {
                cachedResponseM93970d = null;
            }
            if (cachedResponseM93970d == null) {
                return null;
            }
            C13371cr c13371cr = new C13371cr(context, cachedResponseM93970d.m98922d(), cachedResponseM93970d.m98924f(), cachedResponseM93970d.m98923e());
            c13371cr.m94102a(C13371cr.a.CACHE);
            return c13371cr;
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: d */
        public final CachedResponse m93970d(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            JSONObject jSONObjectM93967a = m93967a(context);
            String cachedAppKey = jSONObjectM93967a.optString("appKey");
            String cachedUserId = jSONObjectM93967a.optString("userId");
            String cachedSettings = jSONObjectM93967a.optString(C13371cr.f99728n);
            Intrinsics.m151743i(cachedAppKey, "cachedAppKey");
            Intrinsics.m151743i(cachedUserId, "cachedUserId");
            Intrinsics.m151743i(cachedSettings, "cachedSettings");
            return new CachedResponse(cachedAppKey, cachedUserId, cachedSettings);
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m93964a(@NotNull Context context) {
        return INSTANCE.m93968b(context);
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final C13371cr m93965b(@NotNull Context context) {
        return INSTANCE.m93969c(context);
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final CachedResponse m93966c(@NotNull Context context) {
        return INSTANCE.m93970d(context);
    }
}
