package androidx.webkit;

import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pair;
import androidx.webkit.internal.AssetHelper;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class WebViewAssetLoader {

    /* JADX INFO: renamed from: a */
    private final List f48322a;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class AssetsPathHandler implements PathHandler {

        /* JADX INFO: renamed from: a */
        private AssetHelper f48323a;

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        /* JADX INFO: renamed from: a */
        public WebResourceResponse mo41453a(String str) {
            try {
                return new WebResourceResponse(AssetHelper.m41539e(str), null, this.f48323a.m41543g(str));
            } catch (IOException e3) {
                Log.e("WebViewAssetLoader", "Error opening asset path: " + str, e3);
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f48324a;

        /* JADX INFO: renamed from: b */
        private String f48325b = "appassets.androidplatform.net";

        /* JADX INFO: renamed from: c */
        private final List f48326c = new ArrayList();

        /* JADX INFO: renamed from: a */
        public Builder m41454a(String str, PathHandler pathHandler) {
            this.f48326c.add(Pair.m27659a(str, pathHandler));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public WebViewAssetLoader m41455b() {
            ArrayList arrayList = new ArrayList();
            for (Pair pair : this.f48326c) {
                arrayList.add(new PathMatcher(this.f48325b, (String) pair.f35869a, this.f48324a, (PathHandler) pair.f35870b));
            }
            return new WebViewAssetLoader(arrayList);
        }

        /* JADX INFO: renamed from: c */
        public Builder m41456c(String str) {
            this.f48325b = str;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class InternalStoragePathHandler implements PathHandler {

        /* JADX INFO: renamed from: b */
        private static final String[] f48327b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};

        /* JADX INFO: renamed from: a */
        private final File f48328a;

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        /* JADX INFO: renamed from: a */
        public WebResourceResponse mo41453a(String str) {
            try {
                File fileM41536b = AssetHelper.m41536b(this.f48328a, str);
                if (fileM41536b != null) {
                    return new WebResourceResponse(AssetHelper.m41539e(str), null, AssetHelper.m41541h(fileM41536b));
                }
                Log.e("WebViewAssetLoader", String.format("The requested file: %s is outside the mounted directory: %s", str, this.f48328a));
                return new WebResourceResponse(null, null, null);
            } catch (IOException e3) {
                Log.e("WebViewAssetLoader", "Error opening the requested path: " + str, e3);
            }
        }
    }

    public interface PathHandler {
        /* JADX INFO: renamed from: a */
        WebResourceResponse mo41453a(String str);
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class PathMatcher {

        /* JADX INFO: renamed from: a */
        final boolean f48329a;

        /* JADX INFO: renamed from: b */
        final String f48330b;

        /* JADX INFO: renamed from: c */
        final String f48331c;

        /* JADX INFO: renamed from: d */
        final PathHandler f48332d;

        PathMatcher(String str, String str2, boolean z2, PathHandler pathHandler) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f48330b = str;
            this.f48331c = str2;
            this.f48329a = z2;
            this.f48332d = pathHandler;
        }

        /* JADX INFO: renamed from: a */
        public String m41457a(String str) {
            return str.replaceFirst(this.f48331c, "");
        }

        /* JADX INFO: renamed from: b */
        public PathHandler m41458b(Uri uri) {
            if (uri.getScheme().equals("http") && !this.f48329a) {
                return null;
            }
            if ((uri.getScheme().equals("http") || uri.getScheme().equals(HttpRequest.DEFAULT_SCHEME)) && uri.getAuthority().equals(this.f48330b) && uri.getPath().startsWith(this.f48331c)) {
                return this.f48332d;
            }
            return null;
        }
    }

    public static final class ResourcesPathHandler implements PathHandler {

        /* JADX INFO: renamed from: a */
        private AssetHelper f48333a;

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        /* JADX INFO: renamed from: a */
        public WebResourceResponse mo41453a(String str) {
            try {
                return new WebResourceResponse(AssetHelper.m41539e(str), null, this.f48333a.m41544i(str));
            } catch (Resources.NotFoundException e3) {
                Log.e("WebViewAssetLoader", "Resource not found from the path: " + str, e3);
                return new WebResourceResponse(null, null, null);
            } catch (IOException e4) {
                Log.e("WebViewAssetLoader", "Error opening resource from the path: " + str, e4);
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    WebViewAssetLoader(List list) {
        this.f48322a = list;
    }

    /* JADX INFO: renamed from: a */
    public WebResourceResponse m41452a(Uri uri) {
        WebResourceResponse webResourceResponseMo41453a;
        for (PathMatcher pathMatcher : this.f48322a) {
            PathHandler pathHandlerM41458b = pathMatcher.m41458b(uri);
            if (pathHandlerM41458b != null && (webResourceResponseMo41453a = pathHandlerM41458b.mo41453a(pathMatcher.m41457a(uri.getPath()))) != null) {
                return webResourceResponseMo41453a;
            }
        }
        return null;
    }
}
