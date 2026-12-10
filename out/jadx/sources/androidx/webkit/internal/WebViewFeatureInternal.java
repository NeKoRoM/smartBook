package androidx.webkit.internal;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes11.dex */
public class WebViewFeatureInternal {

    /* JADX INFO: renamed from: a */
    public static final ApiFeature.C3502M f48399a = new ApiFeature.C3502M("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");

    /* JADX INFO: renamed from: b */
    public static final ApiFeature.C3502M f48401b = new ApiFeature.C3502M("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");

    /* JADX INFO: renamed from: c */
    public static final ApiFeature.C3504O f48403c = new ApiFeature.C3504O("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");

    /* JADX INFO: renamed from: d */
    public static final ApiFeature.C3503N f48405d = new ApiFeature.C3503N("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");

    /* JADX INFO: renamed from: e */
    public static final ApiFeature.O_MR1 f48407e = new ApiFeature.O_MR1("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    /* JADX INFO: renamed from: f */
    public static final ApiFeature.O_MR1 f48409f = new ApiFeature.O_MR1("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: g */
    public static final ApiFeature.O_MR1 f48411g = new ApiFeature.O_MR1("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: h */
    public static final ApiFeature.O_MR1 f48412h = new ApiFeature.O_MR1("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: i */
    public static final ApiFeature.O_MR1 f48413i = new ApiFeature.O_MR1("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: j */
    public static final ApiFeature.O_MR1 f48414j = new ApiFeature.O_MR1("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");

    /* JADX INFO: renamed from: k */
    public static final ApiFeature.C3503N f48415k = new ApiFeature.C3503N("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");

    /* JADX INFO: renamed from: l */
    public static final ApiFeature.C3503N f48416l = new ApiFeature.C3503N("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");

    /* JADX INFO: renamed from: m */
    public static final ApiFeature.C3503N f48417m = new ApiFeature.C3503N("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");

    /* JADX INFO: renamed from: n */
    public static final ApiFeature.C3503N f48418n = new ApiFeature.C3503N("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");

    /* JADX INFO: renamed from: o */
    public static final ApiFeature.C3503N f48419o = new ApiFeature.C3503N("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");

    /* JADX INFO: renamed from: p */
    public static final ApiFeature.C3503N f48420p = new ApiFeature.C3503N("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");

    /* JADX INFO: renamed from: q */
    public static final ApiFeature.C3502M f48421q = new ApiFeature.C3502M("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");

    /* JADX INFO: renamed from: r */
    public static final ApiFeature.C3502M f48422r = new ApiFeature.C3502M("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");

    /* JADX INFO: renamed from: s */
    public static final ApiFeature.C3503N f48423s = new ApiFeature.C3503N("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");

    /* JADX INFO: renamed from: t */
    public static final ApiFeature.O_MR1 f48424t = new ApiFeature.O_MR1("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");

    /* JADX INFO: renamed from: u */
    public static final ApiFeature.C3503N f48425u = new ApiFeature.C3503N("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");

    /* JADX INFO: renamed from: v */
    public static final ApiFeature.C3502M f48426v = new ApiFeature.C3502M("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");

    /* JADX INFO: renamed from: w */
    public static final ApiFeature.C3502M f48427w = new ApiFeature.C3502M("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");

    /* JADX INFO: renamed from: x */
    public static final ApiFeature.O_MR1 f48428x = new ApiFeature.O_MR1("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");

    /* JADX INFO: renamed from: y */
    public static final ApiFeature.O_MR1 f48429y = new ApiFeature.O_MR1("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");

    /* JADX INFO: renamed from: z */
    public static final ApiFeature.O_MR1 f48430z = new ApiFeature.O_MR1("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");

    /* JADX INFO: renamed from: A */
    public static final ApiFeature.C3502M f48373A = new ApiFeature.C3502M("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");

    /* JADX INFO: renamed from: B */
    public static final ApiFeature.C3502M f48374B = new ApiFeature.C3502M("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");

    /* JADX INFO: renamed from: C */
    public static final ApiFeature.NoFramework f48375C = new ApiFeature.NoFramework("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");

    /* JADX INFO: renamed from: D */
    public static final ApiFeature.C3502M f48376D = new ApiFeature.C3502M("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");

    /* JADX INFO: renamed from: E */
    public static final ApiFeature.C3502M f48377E = new ApiFeature.C3502M("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");

    /* JADX INFO: renamed from: F */
    public static final ApiFeature.C3502M f48378F = new ApiFeature.C3502M("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");

    /* JADX INFO: renamed from: G */
    public static final ApiFeature.C3502M f48379G = new ApiFeature.C3502M("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");

    /* JADX INFO: renamed from: H */
    public static final ApiFeature.C3504O f48380H = new ApiFeature.C3504O("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");

    /* JADX INFO: renamed from: I */
    public static final ApiFeature.C3504O f48381I = new ApiFeature.C3504O("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");

    /* JADX INFO: renamed from: J */
    public static final ApiFeature.C3506Q f48382J = new ApiFeature.C3506Q("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");

    /* JADX INFO: renamed from: K */
    public static final ApiFeature.C3506Q f48383K = new ApiFeature.C3506Q("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");

    /* JADX INFO: renamed from: L */
    public static final ApiFeature.C3505P f48384L = new ApiFeature.C3505P("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");

    /* JADX INFO: renamed from: M */
    public static final StartupApiFeature.C3512P f48385M = new StartupApiFeature.C3512P("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");

    /* JADX INFO: renamed from: N */
    public static final StartupApiFeature.NoFramework f48386N = new StartupApiFeature.NoFramework("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");

    /* JADX INFO: renamed from: O */
    public static final ApiFeature.C3506Q f48387O = new ApiFeature.C3506Q("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");

    /* JADX INFO: renamed from: P */
    public static final ApiFeature.C3507T f48388P = new ApiFeature.C3507T("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING") { // from class: androidx.webkit.internal.WebViewFeatureInternal.1

        /* JADX INFO: renamed from: d */
        private final Pattern f48431d = Pattern.compile("\\A\\d+");

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: c */
        public boolean mo41475c() {
            boolean zMo41475c = super.mo41475c();
            if (!zMo41475c || Build.VERSION.SDK_INT >= 29) {
                return zMo41475c;
            }
            PackageInfo packageInfoM41461c = WebViewCompat.m41461c();
            if (packageInfoM41461c == null) {
                return false;
            }
            Matcher matcher = this.f48431d.matcher(packageInfoM41461c.versionName);
            return matcher.find() && Integer.parseInt(packageInfoM41461c.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    };

    /* JADX INFO: renamed from: Q */
    public static final ApiFeature.NoFramework f48389Q = new ApiFeature.NoFramework("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");

    /* JADX INFO: renamed from: R */
    public static final ApiFeature.NoFramework f48390R = new ApiFeature.NoFramework("MULTI_PROCESS", "MULTI_PROCESS_QUERY");

    /* JADX INFO: renamed from: S */
    public static final ApiFeature.C3506Q f48391S = new ApiFeature.C3506Q("FORCE_DARK", "FORCE_DARK");

    /* JADX INFO: renamed from: T */
    public static final ApiFeature.NoFramework f48392T = new ApiFeature.NoFramework("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");

    /* JADX INFO: renamed from: U */
    public static final ApiFeature.NoFramework f48393U = new ApiFeature.NoFramework("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");

    /* JADX INFO: renamed from: V */
    public static final ApiFeature.NoFramework f48394V = new ApiFeature.NoFramework("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");

    /* JADX INFO: renamed from: W */
    public static final ApiFeature.NoFramework f48395W = new ApiFeature.NoFramework("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");

    /* JADX INFO: renamed from: X */
    public static final ApiFeature.NoFramework f48396X = new ApiFeature.NoFramework("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");

    /* JADX INFO: renamed from: Y */
    public static final ApiFeature.NoFramework f48397Y = new ApiFeature.NoFramework("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");

    /* JADX INFO: renamed from: Z */
    public static final ApiFeature.NoFramework f48398Z = new ApiFeature.NoFramework("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    /* JADX INFO: renamed from: a0 */
    public static final ApiFeature.NoFramework f48400a0 = new ApiFeature.NoFramework("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");

    /* JADX INFO: renamed from: b0 */
    public static final ApiFeature.NoFramework f48402b0 = new ApiFeature.NoFramework("USER_AGENT_METADATA", "USER_AGENT_METADATA");

    /* JADX INFO: renamed from: c0 */
    public static final ApiFeature.NoFramework f48404c0 = new ApiFeature.NoFramework("MULTI_PROFILE", "MULTI_PROFILE") { // from class: androidx.webkit.internal.WebViewFeatureInternal.2
        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: c */
        public boolean mo41475c() {
            if (super.mo41475c() && WebViewFeature.m41469a("MULTI_PROCESS")) {
                return WebViewCompat.m41466h();
            }
            return false;
        }
    };

    /* JADX INFO: renamed from: d0 */
    public static final ApiFeature.NoFramework f48406d0 = new ApiFeature.NoFramework("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");

    /* JADX INFO: renamed from: e0 */
    public static final ApiFeature.NoFramework f48408e0 = new ApiFeature.NoFramework("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");

    /* JADX INFO: renamed from: f0 */
    public static final ApiFeature.NoFramework f48410f0 = new ApiFeature.NoFramework("MUTE_AUDIO", "MUTE_AUDIO");

    /* JADX INFO: renamed from: a */
    public static UnsupportedOperationException m41562a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m41563b(String str) {
        return m41564c(str, ApiFeature.m41472d());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m41564c(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ConditionallySupportedFeature conditionallySupportedFeature = (ConditionallySupportedFeature) it.next();
            if (conditionallySupportedFeature.mo41473a().equals(str)) {
                hashSet.add(conditionallySupportedFeature);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((ConditionallySupportedFeature) it2.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}
