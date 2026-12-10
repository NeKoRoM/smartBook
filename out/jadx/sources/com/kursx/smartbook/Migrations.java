package com.kursx.smartbook;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import app.cash.sqldelight.p011db.SqlDriver;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.news.Update;
import com.kursx.smartbook.news.UpdatesPrefs;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FileLogger;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B£\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\b\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\b\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010#J\u000f\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010#J\u000f\u0010)\u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010#J\u001c\u0010,\u001a\u00020\u001f*\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001fH\u0002¢\u0006\u0004\b.\u0010#J\u000f\u0010/\u001a\u00020\u001fH\u0002¢\u0006\u0004\b/\u0010#J\u000f\u00100\u001a\u00020\u001fH\u0002¢\u0006\u0004\b0\u0010#J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001fH\u0002¢\u0006\u0004\b4\u0010#J\r\u00105\u001a\u00020\u001f¢\u0006\u0004\b5\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010?R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010?R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010?R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010?R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010?R\u001b\u0010H\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010F\u001a\u0004\bD\u0010G¨\u0006I"}, m150671d2 = {"Lcom/kursx/smartbook/Migrations;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/colors/ColorPreferences;", "colorPreferences", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "newsPrefs", "Lapp/cash/sqldelight/db/SqlDriver;", "sqlDriver", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;", "unnecessaryFilesMigration", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V", "", "oldVersion", "", "j", "(I)V", CampaignEx.JSON_KEY_AD_Q, "()V", TtmlNode.TAG_P, "o", C13832nb.f102296q, "m", "w", "v", "", "query", "x", "(Lapp/cash/sqldelight/db/SqlDriver;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "t", "s", "Lkotlinx/coroutines/Job;", "r", "()Lkotlinx/coroutines/Job;", "l", CampaignEx.JSON_KEY_AD_K, "a", "Lkotlinx/coroutines/CoroutineScope;", "getApplicationScope", "()Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljavax/inject/Provider;", "e", "f", "g", "h", "i", "Lcom/kursx/smartbook/shared/FileLogger;", "Lkotlin/Lazy;", "()Lcom/kursx/smartbook/shared/FileLogger;", "fileLogger", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Migrations {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider colorPreferences;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Provider remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Provider directoriesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Provider encrData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Provider newsPrefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Provider sqlDriver;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Provider profile;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Provider knownWordsRepository;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Provider unnecessaryFilesMigration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy fileLogger;

    public Migrations(CoroutineScope applicationScope, Context context, Preferences preferences, Provider colorPreferences, Provider remoteConfig, Provider directoriesManager, Provider encrData, Provider newsPrefs, Provider sqlDriver, Provider profile, Provider knownWordsRepository, Provider unnecessaryFilesMigration) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(colorPreferences, "colorPreferences");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(newsPrefs, "newsPrefs");
        Intrinsics.m151744j(sqlDriver, "sqlDriver");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(unnecessaryFilesMigration, "unnecessaryFilesMigration");
        this.applicationScope = applicationScope;
        this.context = context;
        this.preferences = preferences;
        this.colorPreferences = colorPreferences;
        this.remoteConfig = remoteConfig;
        this.directoriesManager = directoriesManager;
        this.encrData = encrData;
        this.newsPrefs = newsPrefs;
        this.sqlDriver = sqlDriver;
        this.profile = profile;
        this.knownWordsRepository = knownWordsRepository;
        this.unnecessaryFilesMigration = unnecessaryFilesMigration;
        this.fileLogger = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Migrations.m100022h(this.f121667b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final FileLogger m100022h(Migrations migrations) {
        CoroutineScope coroutineScope = migrations.applicationScope;
        Object obj = migrations.directoriesManager.get();
        Intrinsics.m151743i(obj, "get(...)");
        return new FileLogger(coroutineScope, (DirectoriesManager) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final FileLogger m100023i() {
        return (FileLogger) this.fileLogger.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final void m100024j(int oldVersion) {
        if (oldVersion != 15) {
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new Migrations$logStart$1(this, oldVersion, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m100025l() {
        ((ColorPreferences) this.colorPreferences.get()).m101012d(true, this.preferences.m104943d(new KeyValue(SBKey.NIGHT_LEARNT_COLOR.f112627c, Integer.valueOf(this.preferences.m104943d(new KeyValue(SBKey.NIGHT_TEXT_COLOR.f112630c, Integer.valueOf(ContextCompat.getColor(this.context, com.kursx.smartbook.res.R.color.f114213y))))))));
        ((ColorPreferences) this.colorPreferences.get()).m101012d(false, this.preferences.m104943d(new KeyValue(SBKey.LEARNT_COLOR.f112615c, Integer.valueOf(this.preferences.m104943d(new KeyValue(SBKey.TEXT_COLOR.f112725c, Integer.valueOf(ContextCompat.getColor(this.context, com.kursx.smartbook.res.R.color.f114198j))))))));
    }

    /* JADX INFO: renamed from: m */
    private final void m100026m() {
        if (!((Profile) this.profile.get()).m108398e()) {
            this.preferences.m104937I(SBKey.TRANSLATORS_BUTTON_CLICK.f112732c);
        } else {
            Preferences preferences = this.preferences;
            preferences.m104931C(SBKey.TRANSLATORS_BUTTON_CLICK.f112732c, ExtensionsKt.m108731c(DateTime.f117260a.m108206f(preferences)));
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m100027n() {
        EncrDataImpl encrDataImpl = (EncrDataImpl) this.encrData.get();
        Preferences preferences = this.preferences;
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        String strM104958u = preferences.m104958u(new SBKey(aSCIISecrets.m108134c(), null, 2, null));
        if (strM104958u != null) {
            encrDataImpl.m108250e(strM104958u);
        }
        String strM104958u2 = this.preferences.m104958u(new SBKey(aSCIISecrets.m108157z(), null, 2, null));
        if (strM104958u2 != null) {
            encrDataImpl.m108253h(strM104958u2);
        }
        String strM104958u3 = this.preferences.m104958u(new SBKey(aSCIISecrets.m108153v(), null, 2, null));
        if (strM104958u3 != null) {
            encrDataImpl.m108252g(strM104958u3);
        }
        String strM104958u4 = this.preferences.m104958u(new SBKey(aSCIISecrets.m108148q(), null, 2, null));
        if (strM104958u4 != null) {
            encrDataImpl.m108251f(strM104958u4);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m100028o() {
        BuildersKt__BuildersKt.m158290b(null, new Migrations$migration12$1(this, null), 1, null);
    }

    /* JADX INFO: renamed from: p */
    private final void m100029p() {
        this.preferences.m104937I(SBKey.ADS_DISABLED_TO.f112567c);
    }

    /* JADX INFO: renamed from: q */
    private final void m100030q() {
        this.preferences.m104931C(SBKey.TrialUpdate.f112735c, DateTime.f117260a.m108212m());
        if (Random.INSTANCE.mo151841j(10) == 0) {
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new Migrations$migration15$1(this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: r */
    private final Job m100031r() {
        return BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158454b(), null, new Migrations$migration2$1(this, null), 2, null);
    }

    /* JADX INFO: renamed from: s */
    private final void m100032s() {
        ((EncrDataImpl) this.encrData.get()).mo101038b(this.preferences.m104947h(SBKey.INSTALL_DATE.f112606c, "2000-01-01"));
    }

    /* JADX INFO: renamed from: t */
    private final void m100033t() {
        if (((UpdatesPrefs) this.newsPrefs.get()).m104163a(Update.UpdateOxford.getValue())) {
            return;
        }
        Iterator it = CollectionsKt.m151119f1(Update.m104131b(), 37).iterator();
        while (it.hasNext()) {
            ((UpdatesPrefs) this.newsPrefs.get()).m104165c(((Update) it.next()).getValue());
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m100034u() {
        if (this.preferences.mo104948i("narrator_fix") == null) {
            this.preferences.m104937I(SBKey.SETTINGS_NARRATOR.f112689c);
            this.preferences.mo104935G("narrator_fix", "narrator_fix");
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m100035v() {
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new Migrations$migration6$1((SqlDriver) this.sqlDriver.get(), this, null), 3, null);
    }

    /* JADX INFO: renamed from: w */
    private final void m100036w() {
        Profile profile = (Profile) this.profile.get();
        if (profile.getUser().getValue() != null) {
            UserDto userDto = (UserDto) profile.getUser().getValue();
            String email = userDto != null ? userDto.getEmail() : null;
            if (email == null || email.length() == 0) {
                ((Profile) this.profile.get()).m108395b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Object m100037x(SqlDriver sqlDriver, String str, Continuation continuation) {
        Object objMo42628d = SqlDriver.DefaultImpls.m42652a((SqlDriver) this.sqlDriver.get(), null, str, 0, null, 8, null).mo42628d(continuation);
        return objMo42628d == IntrinsicsKt.m151432f() ? objMo42628d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public final void m100038k() {
        Preferences preferences = this.preferences;
        SBKey.MIGRATION migration = SBKey.MIGRATION.f112616c;
        int iM104944e = preferences.m104944e(migration, 0);
        m100024j(iM104944e);
        if (iM104944e < 1) {
            m100025l();
        }
        if (iM104944e < 2) {
            m100031r();
        }
        if (iM104944e < 3) {
            m100032s();
        }
        if (iM104944e < 4) {
            m100033t();
        }
        if (iM104944e < 5) {
            m100034u();
        }
        if (iM104944e < 6) {
            m100035v();
        }
        if (iM104944e < 9) {
            m100036w();
        }
        if (iM104944e < 10) {
            m100026m();
        }
        if (iM104944e < 11) {
            m100027n();
        }
        if (iM104944e < 12) {
            m100028o();
        }
        if (iM104944e < 13) {
            m100029p();
        }
        if (iM104944e < 15) {
            m100030q();
        }
        this.preferences.m104929A(migration, 15);
    }
}
