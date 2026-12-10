package androidx.compose.p005ui.text.input;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001)BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u001d\u0010\n\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b!\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, m150671d2 = {"Landroidx/compose/ui/text/input/ImeOptions;", "", "", "singleLine", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "capitalization", "autoCorrect", "Landroidx/compose/ui/text/input/KeyboardType;", "keyboardType", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "platformImeOptions", "Landroidx/compose/ui/text/intl/LocaleList;", "hintLocales", "<init>", "(ZIZIILandroidx/compose/ui/text/input/PlatformImeOptions;Landroidx/compose/ui/text/intl/LocaleList;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Z", "h", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "e", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "g", "()Landroidx/compose/ui/text/input/PlatformImeOptions;", "Landroidx/compose/ui/text/intl/LocaleList;", "()Landroidx/compose/ui/text/intl/LocaleList;", "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ImeOptions {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final ImeOptions f30335i = new ImeOptions(false, 0, false, 0, 0, null, null, 127, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean singleLine;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int capitalization;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean autoCorrect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int keyboardType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final int imeAction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final PlatformImeOptions platformImeOptions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final LocaleList hintLocales;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/text/input/ImeOptions$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/ImeOptions;", "Default", "Landroidx/compose/ui/text/input/ImeOptions;", "a", "()Landroidx/compose/ui/text/input/ImeOptions;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ImeOptions m23029a() {
            return ImeOptions.f30335i;
        }
    }

    private ImeOptions(boolean z2, int i3, boolean z3, int i4, int i5, PlatformImeOptions platformImeOptions, LocaleList localeList) {
        this.singleLine = z2;
        this.capitalization = i3;
        this.autoCorrect = z3;
        this.keyboardType = i4;
        this.imeAction = i5;
        this.platformImeOptions = platformImeOptions;
        this.hintLocales = localeList;
    }

    public /* synthetic */ ImeOptions(boolean z2, int i3, boolean z3, int i4, int i5, PlatformImeOptions platformImeOptions, LocaleList localeList, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z2, (i6 & 2) != 0 ? KeyboardCapitalization.INSTANCE.m23058b() : i3, (i6 & 4) != 0 ? true : z3, (i6 & 8) != 0 ? KeyboardType.INSTANCE.m23086h() : i4, (i6 & 16) != 0 ? ImeAction.INSTANCE.m23012a() : i5, (i6 & 32) != 0 ? null : platformImeOptions, (i6 & 64) != 0 ? LocaleList.INSTANCE.m23192b() : localeList, null);
    }

    public /* synthetic */ ImeOptions(boolean z2, int i3, boolean z3, int i4, int i5, PlatformImeOptions platformImeOptions, LocaleList localeList, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, i3, z3, i4, i5, platformImeOptions, localeList);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getAutoCorrect() {
        return this.autoCorrect;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCapitalization() {
        return this.capitalization;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LocaleList getHintLocales() {
        return this.hintLocales;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getImeAction() {
        return this.imeAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImeOptions)) {
            return false;
        }
        ImeOptions imeOptions = (ImeOptions) other;
        return this.singleLine == imeOptions.singleLine && KeyboardCapitalization.m23053i(this.capitalization, imeOptions.capitalization) && this.autoCorrect == imeOptions.autoCorrect && KeyboardType.m23075n(this.keyboardType, imeOptions.keyboardType) && ImeAction.m23008m(this.imeAction, imeOptions.imeAction) && Intrinsics.m151739e(this.platformImeOptions, imeOptions.platformImeOptions) && Intrinsics.m151739e(this.hintLocales, imeOptions.hintLocales);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getKeyboardType() {
        return this.keyboardType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PlatformImeOptions getPlatformImeOptions() {
        return this.platformImeOptions;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    public int hashCode() {
        int iM3176a = ((((((((AbstractC0536a.m3176a(this.singleLine) * 31) + KeyboardCapitalization.m23054j(this.capitalization)) * 31) + AbstractC0536a.m3176a(this.autoCorrect)) * 31) + KeyboardType.m23076o(this.keyboardType)) * 31) + ImeAction.m23009n(this.imeAction)) * 31;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        return ((iM3176a + (platformImeOptions != null ? platformImeOptions.hashCode() : 0)) * 31) + this.hintLocales.hashCode();
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.singleLine + ", capitalization=" + ((Object) KeyboardCapitalization.m23055k(this.capitalization)) + ", autoCorrect=" + this.autoCorrect + ", keyboardType=" + ((Object) KeyboardType.m23077p(this.keyboardType)) + ", imeAction=" + ((Object) ImeAction.m23010o(this.imeAction)) + ", platformImeOptions=" + this.platformImeOptions + ", hintLocales=" + this.hintLocales + ')';
    }
}
