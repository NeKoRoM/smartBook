package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.provider.FontRequest;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class DefaultEmojiCompatConfig {

    /* JADX INFO: loaded from: classes2.dex */
    @RestrictTo
    public static class DefaultEmojiCompatConfigFactory {

        /* JADX INFO: renamed from: a */
        private final DefaultEmojiCompatConfigHelper f37317a;

        public DefaultEmojiCompatConfigFactory(DefaultEmojiCompatConfigHelper defaultEmojiCompatConfigHelper) {
            this.f37317a = defaultEmojiCompatConfigHelper == null ? m30404e() : defaultEmojiCompatConfigHelper;
        }

        /* JADX INFO: renamed from: a */
        private EmojiCompat.Config m30401a(Context context, FontRequest fontRequest) {
            if (fontRequest == null) {
                return null;
            }
            return new FontRequestEmojiCompatConfig(context, fontRequest);
        }

        /* JADX INFO: renamed from: b */
        private List m30402b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* JADX INFO: renamed from: d */
        private FontRequest m30403d(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new FontRequest(str, str2, "emojicompat-emoji-font", m30402b(this.f37317a.mo30410b(packageManager, str2)));
        }

        /* JADX INFO: renamed from: e */
        private static DefaultEmojiCompatConfigHelper m30404e() {
            return Build.VERSION.SDK_INT >= 28 ? new DefaultEmojiCompatConfigHelper_API28() : new DefaultEmojiCompatConfigHelper_API19();
        }

        /* JADX INFO: renamed from: f */
        private boolean m30405f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        private ProviderInfo m30406g(PackageManager packageManager) {
            Iterator it = this.f37317a.mo30411c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo30409a = this.f37317a.mo30409a((ResolveInfo) it.next());
                if (m30405f(providerInfoMo30409a)) {
                    return providerInfoMo30409a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public EmojiCompat.Config m30407c(Context context) {
            return m30401a(context, m30408h(context));
        }

        /* JADX INFO: renamed from: h */
        FontRequest m30408h(Context context) {
            PackageManager packageManager = context.getPackageManager();
            Preconditions.m27671i(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM30406g = m30406g(packageManager);
            if (providerInfoM30406g == null) {
                return null;
            }
            try {
                return m30403d(providerInfoM30406g, packageManager);
            } catch (PackageManager.NameNotFoundException e3) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e3);
                return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RestrictTo
    public static class DefaultEmojiCompatConfigHelper {
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo30409a(ResolveInfo resolveInfo) {
            throw new IllegalStateException("Unable to get provider info prior to API 19");
        }

        /* JADX INFO: renamed from: b */
        public Signature[] mo30410b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        /* JADX INFO: renamed from: c */
        public List mo30411c(PackageManager packageManager, Intent intent, int i3) {
            return Collections.emptyList();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    @RestrictTo
    public static class DefaultEmojiCompatConfigHelper_API19 extends DefaultEmojiCompatConfigHelper {
        @Override // androidx.emoji2.text.DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo30409a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper
        /* JADX INFO: renamed from: c */
        public List mo30411c(PackageManager packageManager, Intent intent, int i3) {
            return packageManager.queryIntentContentProviders(intent, i3);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    @RestrictTo
    public static class DefaultEmojiCompatConfigHelper_API28 extends DefaultEmojiCompatConfigHelper_API19 {
        @Override // androidx.emoji2.text.DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper
        /* JADX INFO: renamed from: b */
        public Signature[] mo30410b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* JADX INFO: renamed from: a */
    public static FontRequestEmojiCompatConfig m30400a(Context context) {
        return (FontRequestEmojiCompatConfig) new DefaultEmojiCompatConfigFactory(null).m30407c(context);
    }
}
