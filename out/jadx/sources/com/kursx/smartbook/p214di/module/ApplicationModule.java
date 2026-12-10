package com.kursx.smartbook.p214di.module;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.SmartBook;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.TranslatorImageDirtyHack;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import dagger.Module;
import dagger.hilt.InstallIn;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/ApplicationModule;", "", "<init>", "()V", "Lcom/kursx/smartbook/common/InstalledFrom;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/common/InstalledFrom;", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "userEmailProvider", "", "g", "(Lcom/kursx/smartbook/auth/UserEmailProvider;)Ljava/lang/String;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "c", "(Lcom/kursx/smartbook/prefs/Preferences;Landroid/content/Context;)Lcom/kursx/smartbook/common/files/DirectoriesManager;", "Lcom/kursx/smartbook/server/TranslatorImageDirtyHack;", "h", "()Lcom/kursx/smartbook/server/TranslatorImageDirtyHack;", "Lcom/kursx/smartbook/colors/ColorPreferences;", "a", "(Landroid/content/Context;)Lcom/kursx/smartbook/colors/ColorPreferences;", "e", "(Landroid/content/Context;)Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/common/RemoteConfig;", "f", "(Landroid/content/Context;)Lcom/kursx/smartbook/common/RemoteConfig;", "Lcom/kursx/smartbook/common/CommonRouter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Lcom/kursx/smartbook/common/CommonRouter;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class ApplicationModule {

    /* JADX INFO: renamed from: a */
    public static final ApplicationModule f108372a = new ApplicationModule();

    private ApplicationModule() {
    }

    /* JADX INFO: renamed from: a */
    public final ColorPreferences m101871a(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100054k().m101788a();
    }

    /* JADX INFO: renamed from: b */
    public final CommonRouter m101872b(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100054k().m101789b();
    }

    /* JADX INFO: renamed from: c */
    public final DirectoriesManager m101873c(Preferences prefs, Context context) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(context, "context");
        return new DirectoriesManager(prefs.m104950k(SBKey.SETTINGS_SAVE_TO_SD.f112699c, false), context);
    }

    /* JADX INFO: renamed from: d */
    public final InstalledFrom m101874d() {
        return new InstalledFrom() { // from class: com.kursx.smartbook.di.module.ApplicationModule$provideInstalledFrom$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public InstalledFrom.Store invoke() {
                for (InstalledFrom.Store store : InstalledFrom.Store.m101047b()) {
                    if (Intrinsics.m151739e(store.getValue(), AndroidStaticDeviceInfoDataSource.STORE_GOOGLE)) {
                        return store;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public final Preferences m101875e(Context context) {
        Intrinsics.m151744j(context, "context");
        Preferences preferencesM101790c = ((SmartBook) context).m100054k().m101790c();
        preferencesM101790c.m104929A(SBKey.VERSION_CODE.f112737c, ContextExtensionsKt.m101035g(context));
        return preferencesM101790c;
    }

    /* JADX INFO: renamed from: f */
    public final RemoteConfig m101876f(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100054k().m101791d();
    }

    /* JADX INFO: renamed from: g */
    public final String m101877g(UserEmailProvider userEmailProvider) {
        Intrinsics.m151744j(userEmailProvider, "userEmailProvider");
        return userEmailProvider.m100153a();
    }

    /* JADX INFO: renamed from: h */
    public final TranslatorImageDirtyHack m101878h() {
        return new TranslatorImageDirtyHack() { // from class: com.kursx.smartbook.di.module.ApplicationModule$translatorImageDirtyHack$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer invoke(Translator translator) {
                Intrinsics.m151744j(translator, "translator");
                return Integer.valueOf(TranslatorExtensionsKt.m110172a(translator));
            }
        };
    }
}
