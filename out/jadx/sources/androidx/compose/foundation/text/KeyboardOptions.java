package androidx.compose.foundation.text;

import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.ImeOptions;
import androidx.compose.p005ui.text.input.KeyboardCapitalization;
import androidx.compose.p005ui.text.input.KeyboardType;
import androidx.compose.p005ui.text.input.PlatformImeOptions;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001?BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b'\u0010\u001aR\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00105\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u00104R\u001a\u00106\u001a\u00020\u00028BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b*\u0010\u001aR\u001a\u00108\u001a\u00020\u00068BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b7\u0010\u001aR\u0014\u00109\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u00103R\u0014\u0010;\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u00104R\u001a\u0010<\u001a\u00020\b8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b0\u0010\u001aR\u0014\u0010>\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006@"}, m150671d2 = {"Landroidx/compose/foundation/text/KeyboardOptions;", "", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "capitalization", "", "autoCorrectEnabled", "Landroidx/compose/ui/text/input/KeyboardType;", "keyboardType", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "platformImeOptions", "showKeyboardOnFocus", "Landroidx/compose/ui/text/intl/LocaleList;", "hintLocales", "<init>", "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "singleLine", "Landroidx/compose/ui/text/input/ImeOptions;", "l", "(Z)Landroidx/compose/ui/text/input/ImeOptions;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "c", "(Landroidx/compose/foundation/text/KeyboardOptions;)Landroidx/compose/foundation/text/KeyboardOptions;", "a", "I", "getCapitalization-IUNYP9k", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Boolean;", "getAutoCorrectEnabled", "()Ljava/lang/Boolean;", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getImeAction-eUduSuo", "e", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "getPlatformImeOptions", "()Landroidx/compose/ui/text/input/PlatformImeOptions;", "f", "getShowKeyboardOnFocus", "g", "Landroidx/compose/ui/text/intl/LocaleList;", "getHintLocales", "()Landroidx/compose/ui/text/intl/LocaleList;", "()Z", "autoCorrectOrDefault", "capitalizationOrDefault", "i", "keyboardTypeOrDefault", "hintLocalesOrDefault", CampaignEx.JSON_KEY_AD_K, "isCompletelyUnspecified", "imeActionOrDefault", "j", "showKeyboardOnFocusOrDefault", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KeyboardOptions {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final KeyboardOptions f10227i = new KeyboardOptions(0, null, 0, 0, null, null, null, 127, null);

    /* JADX INFO: renamed from: j */
    private static final KeyboardOptions f10228j = new KeyboardOptions(0, Boolean.FALSE, KeyboardType.INSTANCE.m23084f(), 0, null, null, null, 121, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int capitalization;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Boolean autoCorrectEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int keyboardType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int imeAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final PlatformImeOptions platformImeOptions;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Boolean showKeyboardOnFocus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final LocaleList hintLocales;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m150671d2 = {"Landroidx/compose/foundation/text/KeyboardOptions$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/KeyboardOptions;", "Default", "Landroidx/compose/foundation/text/KeyboardOptions;", "a", "()Landroidx/compose/foundation/text/KeyboardOptions;", "getDefault$annotations", "SecureTextField", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSecureTextField$foundation_release$annotations", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KeyboardOptions m7121a() {
            return KeyboardOptions.f10227i;
        }

        /* JADX INFO: renamed from: b */
        public final KeyboardOptions m7122b() {
            return KeyboardOptions.f10228j;
        }
    }

    private KeyboardOptions(int i3, Boolean bool, int i4, int i5, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList) {
        this.capitalization = i3;
        this.autoCorrectEnabled = bool;
        this.keyboardType = i4;
        this.imeAction = i5;
        this.platformImeOptions = platformImeOptions;
        this.showKeyboardOnFocus = bool2;
        this.hintLocales = localeList;
    }

    public /* synthetic */ KeyboardOptions(int i3, Boolean bool, int i4, int i5, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? KeyboardCapitalization.INSTANCE.m23060d() : i3, (i6 & 2) != 0 ? null : bool, (i6 & 4) != 0 ? KeyboardType.INSTANCE.m23087i() : i4, (i6 & 8) != 0 ? ImeAction.INSTANCE.m23020i() : i5, (i6 & 16) != 0 ? null : platformImeOptions, (i6 & 32) != 0 ? null : bool2, (i6 & 64) == 0 ? localeList : null, null);
    }

    public /* synthetic */ KeyboardOptions(int i3, Boolean bool, int i4, int i5, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, bool, i4, i5, platformImeOptions, bool2, localeList);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m7111d() {
        Boolean bool = this.autoCorrectEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private final int m7112e() {
        KeyboardCapitalization keyboardCapitalizationM23050f = KeyboardCapitalization.m23050f(this.capitalization);
        int value = keyboardCapitalizationM23050f.getValue();
        KeyboardCapitalization.Companion companion = KeyboardCapitalization.INSTANCE;
        if (KeyboardCapitalization.m23053i(value, companion.m23060d())) {
            keyboardCapitalizationM23050f = null;
        }
        return keyboardCapitalizationM23050f != null ? keyboardCapitalizationM23050f.getValue() : companion.m23058b();
    }

    /* JADX INFO: renamed from: f */
    private final LocaleList m7113f() {
        LocaleList localeList = this.hintLocales;
        return localeList == null ? LocaleList.INSTANCE.m23192b() : localeList;
    }

    /* JADX INFO: renamed from: i */
    private final int m7114i() {
        KeyboardType keyboardTypeM23072k = KeyboardType.m23072k(this.keyboardType);
        int value = keyboardTypeM23072k.getValue();
        KeyboardType.Companion companion = KeyboardType.INSTANCE;
        if (KeyboardType.m23075n(value, companion.m23087i())) {
            keyboardTypeM23072k = null;
        }
        return keyboardTypeM23072k != null ? keyboardTypeM23072k.getValue() : companion.m23086h();
    }

    /* JADX INFO: renamed from: k */
    private final boolean m7115k() {
        return KeyboardCapitalization.m23053i(this.capitalization, KeyboardCapitalization.INSTANCE.m23060d()) && this.autoCorrectEnabled == null && KeyboardType.m23075n(this.keyboardType, KeyboardType.INSTANCE.m23087i()) && ImeAction.m23008m(this.imeAction, ImeAction.INSTANCE.m23020i()) && this.platformImeOptions == null && this.showKeyboardOnFocus == null && this.hintLocales == null;
    }

    /* JADX INFO: renamed from: c */
    public final KeyboardOptions m7116c(KeyboardOptions other) {
        if (other == null || other.m7115k() || Intrinsics.m151739e(other, this)) {
            return this;
        }
        if (m7115k()) {
            return other;
        }
        KeyboardCapitalization keyboardCapitalizationM23050f = KeyboardCapitalization.m23050f(this.capitalization);
        if (KeyboardCapitalization.m23053i(keyboardCapitalizationM23050f.getValue(), KeyboardCapitalization.INSTANCE.m23060d())) {
            keyboardCapitalizationM23050f = null;
        }
        int value = keyboardCapitalizationM23050f != null ? keyboardCapitalizationM23050f.getValue() : other.capitalization;
        Boolean bool = this.autoCorrectEnabled;
        if (bool == null) {
            bool = other.autoCorrectEnabled;
        }
        Boolean bool2 = bool;
        KeyboardType keyboardTypeM23072k = KeyboardType.m23072k(this.keyboardType);
        if (KeyboardType.m23075n(keyboardTypeM23072k.getValue(), KeyboardType.INSTANCE.m23087i())) {
            keyboardTypeM23072k = null;
        }
        int value2 = keyboardTypeM23072k != null ? keyboardTypeM23072k.getValue() : other.keyboardType;
        ImeAction imeActionM23005j = ImeAction.m23005j(this.imeAction);
        ImeAction imeAction = ImeAction.m23008m(imeActionM23005j.getValue(), ImeAction.INSTANCE.m23020i()) ? null : imeActionM23005j;
        int value3 = imeAction != null ? imeAction.getValue() : other.imeAction;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        if (platformImeOptions == null) {
            platformImeOptions = other.platformImeOptions;
        }
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        Boolean bool3 = this.showKeyboardOnFocus;
        if (bool3 == null) {
            bool3 = other.showKeyboardOnFocus;
        }
        Boolean bool4 = bool3;
        LocaleList localeList = this.hintLocales;
        return new KeyboardOptions(value, bool2, value2, value3, platformImeOptions2, bool4, localeList == null ? other.hintLocales : localeList, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyboardOptions)) {
            return false;
        }
        KeyboardOptions keyboardOptions = (KeyboardOptions) other;
        return KeyboardCapitalization.m23053i(this.capitalization, keyboardOptions.capitalization) && Intrinsics.m151739e(this.autoCorrectEnabled, keyboardOptions.autoCorrectEnabled) && KeyboardType.m23075n(this.keyboardType, keyboardOptions.keyboardType) && ImeAction.m23008m(this.imeAction, keyboardOptions.imeAction) && Intrinsics.m151739e(this.platformImeOptions, keyboardOptions.platformImeOptions) && Intrinsics.m151739e(this.showKeyboardOnFocus, keyboardOptions.showKeyboardOnFocus) && Intrinsics.m151739e(this.hintLocales, keyboardOptions.hintLocales);
    }

    /* JADX INFO: renamed from: g */
    public final int m7117g() {
        ImeAction imeActionM23005j = ImeAction.m23005j(this.imeAction);
        int value = imeActionM23005j.getValue();
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (ImeAction.m23008m(value, companion.m23020i())) {
            imeActionM23005j = null;
        }
        return imeActionM23005j != null ? imeActionM23005j.getValue() : companion.m23012a();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getKeyboardType() {
        return this.keyboardType;
    }

    public int hashCode() {
        int iM23054j = KeyboardCapitalization.m23054j(this.capitalization) * 31;
        Boolean bool = this.autoCorrectEnabled;
        int iHashCode = (((((iM23054j + (bool != null ? bool.hashCode() : 0)) * 31) + KeyboardType.m23076o(this.keyboardType)) * 31) + ImeAction.m23009n(this.imeAction)) * 31;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        int iHashCode2 = (iHashCode + (platformImeOptions != null ? platformImeOptions.hashCode() : 0)) * 31;
        Boolean bool2 = this.showKeyboardOnFocus;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        LocaleList localeList = this.hintLocales;
        return iHashCode3 + (localeList != null ? localeList.hashCode() : 0);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7119j() {
        Boolean bool = this.showKeyboardOnFocus;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final ImeOptions m7120l(boolean singleLine) {
        return new ImeOptions(singleLine, m7112e(), m7111d(), m7114i(), m7117g(), this.platformImeOptions, m7113f(), null);
    }

    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) KeyboardCapitalization.m23055k(this.capitalization)) + ", autoCorrectEnabled=" + this.autoCorrectEnabled + ", keyboardType=" + ((Object) KeyboardType.m23077p(this.keyboardType)) + ", imeAction=" + ((Object) ImeAction.m23010o(this.imeAction)) + ", platformImeOptions=" + this.platformImeOptions + "showKeyboardOnFocus=" + this.showKeyboardOnFocus + ", hintLocales=" + this.hintLocales + ')';
    }
}
