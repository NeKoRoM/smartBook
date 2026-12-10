package androidx.compose.p005ui.text.intl;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u001bB\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u000bR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/text/intl/Locale;", "", "Ljava/util/Locale;", "Landroidx/compose/ui/text/intl/PlatformLocale;", "platformLocale", "<init>", "(Ljava/util/Locale;)V", "", "languageTag", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "a", "Ljava/util/Locale;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Locale;", "language", "c", TtmlNode.TAG_REGION, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Locale {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final java.util.Locale platformLocale;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/text/intl/Locale$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/intl/Locale;", "a", "()Landroidx/compose/ui/text/intl/Locale;", "current", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Locale m23185a() {
            return PlatformLocaleKt.m23193a().mo23178b().m23188f(0);
        }
    }

    public Locale(String str) {
        this(PlatformLocaleKt.m23193a().mo23177a(str));
    }

    public Locale(java.util.Locale locale) {
        this.platformLocale = locale;
    }

    /* JADX INFO: renamed from: a */
    public final String m23181a() {
        return this.platformLocale.getLanguage();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final java.util.Locale getPlatformLocale() {
        return this.platformLocale;
    }

    /* JADX INFO: renamed from: c */
    public final String m23183c() {
        return PlatformLocale_jvmKt.m23195b(this.platformLocale);
    }

    /* JADX INFO: renamed from: d */
    public final String m23184d() {
        return PlatformLocale_jvmKt.m23194a(this.platformLocale);
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof Locale)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return Intrinsics.m151739e(m23184d(), ((Locale) other).m23184d());
    }

    public int hashCode() {
        return m23184d().hashCode();
    }

    public String toString() {
        return m23184d();
    }
}
