package androidx.compose.p005ui.autofill;

import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.sdk.AppLovinEventParameters;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/autofill/ContentType;", "", "", "", "contentHints", "<init>", "(Ljava/util/Set;)V", "contentHint", "(Ljava/lang/String;)V", "a", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ContentType {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set contentHints;

    /* JADX INFO: renamed from: c */
    public static final int f26096c = 8;

    /* JADX INFO: renamed from: d */
    private static final ContentType f26097d = new ContentType(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);

    /* JADX INFO: renamed from: e */
    private static final ContentType f26098e = new ContentType("password");

    /* JADX INFO: renamed from: f */
    private static final ContentType f26099f = new ContentType("emailAddress");

    /* JADX INFO: renamed from: g */
    private static final ContentType f26100g = new ContentType("newUsername");

    /* JADX INFO: renamed from: h */
    private static final ContentType f26101h = new ContentType("newPassword");

    /* JADX INFO: renamed from: i */
    private static final ContentType f26102i = new ContentType("postalAddress");

    /* JADX INFO: renamed from: j */
    private static final ContentType f26103j = new ContentType("postalCode");

    /* JADX INFO: renamed from: k */
    private static final ContentType f26104k = new ContentType("creditCardNumber");

    /* JADX INFO: renamed from: l */
    private static final ContentType f26105l = new ContentType("creditCardSecurityCode");

    /* JADX INFO: renamed from: m */
    private static final ContentType f26106m = new ContentType("creditCardExpirationDate");

    /* JADX INFO: renamed from: n */
    private static final ContentType f26107n = new ContentType("creditCardExpirationMonth");

    /* JADX INFO: renamed from: o */
    private static final ContentType f26108o = new ContentType("creditCardExpirationYear");

    /* JADX INFO: renamed from: p */
    private static final ContentType f26109p = new ContentType("creditCardExpirationDay");

    /* JADX INFO: renamed from: q */
    private static final ContentType f26110q = new ContentType("addressCountry");

    /* JADX INFO: renamed from: r */
    private static final ContentType f26111r = new ContentType("addressRegion");

    /* JADX INFO: renamed from: s */
    private static final ContentType f26112s = new ContentType("addressLocality");

    /* JADX INFO: renamed from: t */
    private static final ContentType f26113t = new ContentType("streetAddress");

    /* JADX INFO: renamed from: u */
    private static final ContentType f26114u = new ContentType("extendedAddress");

    /* JADX INFO: renamed from: v */
    private static final ContentType f26115v = new ContentType("extendedPostalCode");

    /* JADX INFO: renamed from: w */
    private static final ContentType f26116w = new ContentType("personName");

    /* JADX INFO: renamed from: x */
    private static final ContentType f26117x = new ContentType("personGivenName");

    /* JADX INFO: renamed from: y */
    private static final ContentType f26118y = new ContentType("personFamilyName");

    /* JADX INFO: renamed from: z */
    private static final ContentType f26119z = new ContentType("personMiddleName");

    /* JADX INFO: renamed from: A */
    private static final ContentType f26082A = new ContentType("personMiddleInitial");

    /* JADX INFO: renamed from: B */
    private static final ContentType f26083B = new ContentType("personNamePrefix");

    /* JADX INFO: renamed from: C */
    private static final ContentType f26084C = new ContentType("personNameSuffix");

    /* JADX INFO: renamed from: D */
    private static final ContentType f26085D = new ContentType("phoneNumber");

    /* JADX INFO: renamed from: E */
    private static final ContentType f26086E = new ContentType("phoneNumberDevice");

    /* JADX INFO: renamed from: F */
    private static final ContentType f26087F = new ContentType("phoneCountryCode");

    /* JADX INFO: renamed from: G */
    private static final ContentType f26088G = new ContentType("phoneNational");

    /* JADX INFO: renamed from: H */
    private static final ContentType f26089H = new ContentType("gender");

    /* JADX INFO: renamed from: I */
    private static final ContentType f26090I = new ContentType("birthDateFull");

    /* JADX INFO: renamed from: J */
    private static final ContentType f26091J = new ContentType("birthDateDay");

    /* JADX INFO: renamed from: K */
    private static final ContentType f26092K = new ContentType("birthDateMonth");

    /* JADX INFO: renamed from: L */
    private static final ContentType f26093L = new ContentType("birthDateYear");

    /* JADX INFO: renamed from: M */
    private static final ContentType f26094M = new ContentType("smsOTPCode");

    public ContentType(String str) {
        this(SetsKt.m151241d(str));
    }

    private ContentType(Set set) {
        this.contentHints = set;
    }
}
