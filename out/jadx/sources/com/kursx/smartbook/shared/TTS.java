package com.kursx.smartbook.shared;

import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.widget.Toast;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.json.C12918ad;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001OB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00132\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\u001aJ\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0012J\u001b\u0010-\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+0*¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\n ,*\u0004\u0018\u00010+0+¢\u0006\u0004\b/\u00100J1\u00104\u001a&\u0012\f\u0012\n ,*\u0004\u0018\u00010202 ,*\u0012\u0012\f\u0012\n ,*\u0004\u0018\u00010202\u0018\u00010301¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>R\u0016\u0010F\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010JR\u0011\u0010N\u001a\u00020<8F¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006P"}, m150671d2 = {"Lcom/kursx/smartbook/shared/TTS;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "engine", "Lkotlin/Function0;", "", "callback", "Landroid/speech/tts/TextToSpeech;", "l", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroid/speech/tts/TextToSpeech;", C12918ad.f95477p, "i", "(Ljava/lang/String;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "block", "r", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "h", "(Lkotlin/jvm/functions/Function0;)V", CampaignEx.JSON_KEY_AD_Q, "()V", "text", "", "speed", "Landroid/speech/tts/UtteranceProgressListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/kursx/smartbook/shared/routing/Router;", "router", "u", "(Ljava/lang/String;Ljava/lang/String;ILandroid/speech/tts/UtteranceProgressListener;Lcom/kursx/smartbook/shared/routing/Router;)V", "language", "t", "(Ljava/lang/String;Landroid/speech/tts/UtteranceProgressListener;Ljava/lang/String;Lcom/kursx/smartbook/shared/routing/Router;I)V", "x", PglCryptUtils.KEY_MESSAGE, "s", "", "Landroid/speech/tts/Voice;", "kotlin.jvm.PlatformType", "z", "()Ljava/util/Set;", "y", "()Landroid/speech/tts/Voice;", "", "Landroid/speech/tts/TextToSpeech$EngineInfo;", "", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "", "c", "Z", "showToasts", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "initialized", "e", "statusSuccess", "f", "I", "maxVoice", "g", "Landroid/speech/tts/TextToSpeech;", "textToSpeech", "Ljava/lang/String;", "localeLang", TtmlNode.TAG_P, "()Z", "isSpeaking", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TTS {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean showToasts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean statusSuccess;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int maxVoice;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private TextToSpeech textToSpeech;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String localeLang;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/shared/TTS$Companion;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m108545a() {
            return CampaignEx.JSON_KEY_AD_K;
        }
    }

    public TTS(Context context, Preferences prefs) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        this.context = context;
        this.prefs = prefs;
        Object systemService = context.getSystemService("audio");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.maxVoice = ((AudioManager) systemService).getStreamMaxVolume(3);
        this.textToSpeech = m108529m(this, Preferences.m104927l(prefs, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null), null, 2, null);
        m108544z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Set m108518A(TTS tts) {
        return tts.textToSpeech.getVoices();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Boolean m108525g(TTS tts) {
        return Boolean.valueOf(tts.textToSpeech.isSpeaking());
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX INFO: renamed from: i */
    private final void m108526i(final String lang) {
        Locale locale;
        if (Intrinsics.m151739e(this.localeLang, lang)) {
            return;
        }
        this.localeLang = lang;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m108532r(new Function0() { // from class: com.kursx.smartbook.shared.x0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TTS.m108527j(this.f118444b, lang, booleanRef);
            }
        });
        if (booleanRef.f175962b) {
            return;
        }
        int iHashCode = lang.hashCode();
        if (iHashCode != 3201) {
            if (iHashCode != 3239) {
                if (iHashCode != 3241) {
                    if (iHashCode != 3276) {
                        if (iHashCode != 3371) {
                            if (iHashCode != 3672) {
                                if (iHashCode != 3683) {
                                    if (iHashCode == 3734 && lang.equals("uk")) {
                                        locale = new Locale("uk", "UA");
                                    } else {
                                        locale = null;
                                    }
                                } else if (lang.equals("sv")) {
                                    locale = new Locale("sv", "SE");
                                } else {
                                    locale = null;
                                }
                            } else if (lang.equals("sk")) {
                                locale = new Locale("sk");
                            } else {
                                locale = null;
                            }
                        } else if (lang.equals("it")) {
                            locale = Locale.ITALIAN;
                        } else {
                            locale = null;
                        }
                    } else if (lang.equals("fr")) {
                        locale = Locale.FRENCH;
                    } else {
                        locale = null;
                    }
                } else if (lang.equals("en")) {
                    locale = Locale.ENGLISH;
                } else {
                    locale = null;
                }
            } else if (lang.equals("el")) {
                locale = new Locale("el", "GR");
            } else {
                locale = null;
            }
        } else if (lang.equals(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
            locale = Locale.GERMAN;
        } else {
            locale = null;
        }
        if (locale != null) {
            this.textToSpeech.setLanguage(locale);
            return;
        }
        if (!ArraysKt.m150978h0(new String[]{"es", "ru", "tr", "pl", "fi", "pt", "cs"}, lang)) {
            this.textToSpeech.setLanguage(new Locale(lang));
            return;
        }
        TextToSpeech textToSpeech = this.textToSpeech;
        Locale locale2 = Locale.getDefault();
        Intrinsics.m151743i(locale2, "getDefault(...)");
        String upperCase = lang.toUpperCase(locale2);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        textToSpeech.setLanguage(new Locale(lang, upperCase));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m108527j(TTS tts, String str, Ref.BooleanRef booleanRef) {
        Object next;
        if (!ExtensionsKt.m108736h()) {
            Gson gson = new Gson();
            Preferences preferences = tts.prefs;
            Object objM87083n = gson.m87083n(preferences.m104947h(SBKey.SETTINGS_VOICES.f112713c.m104992b(Preferences.m104927l(preferences, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null)), JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, String>>() { // from class: com.kursx.smartbook.shared.TTS$changeLocale$1$settings$1
            }.m87432d());
            Intrinsics.m151743i(objM87083n, "fromJson(...)");
            String str2 = (String) ((HashMap) objM87083n).get(str);
            if (str2 != null) {
                Set<Voice> voices = tts.textToSpeech.getVoices();
                Intrinsics.m151743i(voices, "getVoices(...)");
                Iterator<T> it = voices.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.m151739e(((Voice) next).getName(), str2));
                Voice voice = (Voice) next;
                if (voice != null) {
                    tts.textToSpeech.setVoice(voice);
                    booleanRef.f175962b = true;
                    return Unit.f175455a;
                }
            }
            Set<Locale> availableLanguages = tts.textToSpeech.getAvailableLanguages();
            if (availableLanguages != null) {
                for (Locale locale : availableLanguages) {
                    if (Intrinsics.m151739e(locale.getLanguage(), str)) {
                        String country = locale.getCountry();
                        Intrinsics.m151743i(country, "getCountry(...)");
                        if (Intrinsics.m151739e(StringExtensionsKt.m108765d(country), str)) {
                            tts.textToSpeech.setLanguage(locale);
                            booleanRef.f175962b = true;
                            return Unit.f175455a;
                        }
                    }
                }
                for (Locale locale2 : availableLanguages) {
                    if (Intrinsics.m151739e(locale2.getLanguage(), str)) {
                        tts.textToSpeech.setLanguage(locale2);
                        booleanRef.f175962b = true;
                        return Unit.f175455a;
                    }
                }
                for (Locale locale3 : availableLanguages) {
                    String string = locale3.toString();
                    Intrinsics.m151743i(string, "toString(...)");
                    if (StringsKt.m158007W(string, StringExtensionsKt.m108765d(str), false, 2, null)) {
                        tts.textToSpeech.setLanguage(locale3);
                        booleanRef.f175962b = true;
                        return Unit.f175455a;
                    }
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    private final TextToSpeech m108528l(String engine, final Function0 callback) {
        boolean zContains = false;
        this.initialized = false;
        TextToSpeech.OnInitListener onInitListener = new TextToSpeech.OnInitListener() { // from class: com.kursx.smartbook.shared.w0
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i3) {
                TTS.m108531o(this.f118440a, callback, i3);
            }
        };
        try {
            List<TextToSpeech.EngineInfo> engines = new TextToSpeech(this.context, null).getEngines();
            Intrinsics.m151743i(engines, "getEngines(...)");
            List<TextToSpeech.EngineInfo> list = engines;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TextToSpeech.EngineInfo) it.next()).name);
            }
            zContains = arrayList.contains(engine);
        } catch (DeadObjectException e3) {
            e3.printStackTrace();
        } catch (SecurityException e4) {
            e4.printStackTrace();
        }
        return zContains ? new TextToSpeech(this.context, onInitListener, engine) : new TextToSpeech(this.context, onInitListener);
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ TextToSpeech m108529m(TTS tts, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function0 = new Function0() { // from class: com.kursx.smartbook.shared.v0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TTS.m108530n();
                }
            };
        }
        return tts.m108528l(str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m108530n() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m108531o(TTS tts, Function0 function0, int i3) {
        tts.initialized = true;
        boolean z2 = i3 == 0;
        tts.statusSuccess = z2;
        if (z2) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: r */
    private final Object m108532r(Function0 block) {
        try {
            return block.invoke();
        } catch (IllegalArgumentException e3) {
            m108539s("IllegalArgumentException: " + e3.getMessage());
            e3.printStackTrace();
            return null;
        } catch (NullPointerException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m108533v(TTS tts, String str, String str2, int i3, UtteranceProgressListener utteranceProgressListener, Router router, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = tts.prefs.m104944e(SBKey.SETTINGS_SPEED.f112701c, 5);
        }
        tts.m108541u(str, str2, i3, (i4 & 8) != 0 ? null : utteranceProgressListener, (i4 & 16) != 0 ? null : router);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Integer m108534w(TTS tts, int i3, String str, String str2, UtteranceProgressListener utteranceProgressListener) {
        float fM104944e = tts.prefs.m104944e(SBKey.SETTINGS_VOLUME.f112714c, tts.maxVoice) / tts.maxVoice;
        tts.m108526i(str);
        tts.textToSpeech.setSpeechRate(i3 / 10.0f);
        String strJ = StringsKt.m157963J(str2, "\n", " ", false, 4, null);
        if (ExtensionsKt.m108736h()) {
            HashMap<String, String> map = new HashMap<>();
            map.put("volume", String.valueOf(fM104944e));
            map.put("streamType", "3");
            map.put("utteranceId", StringsKt.m158044o1(str2).toString());
            tts.textToSpeech.speak(strJ, 0, map);
        } else {
            String str3 = strJ + System.currentTimeMillis();
            Bundle bundle = new Bundle();
            bundle.putInt("streamType", 3);
            bundle.putFloat("volume", fM104944e);
            bundle.putString("utteranceId", str3);
            tts.textToSpeech.speak(strJ, 0, bundle, str2);
        }
        return Integer.valueOf(tts.textToSpeech.setOnUtteranceProgressListener(utteranceProgressListener));
    }

    /* JADX INFO: renamed from: h */
    public final void m108535h(Function0 callback) {
        Intrinsics.m151744j(callback, "callback");
        this.textToSpeech = m108528l(Preferences.m104927l(this.prefs, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null), callback);
    }

    /* JADX INFO: renamed from: k */
    public final List m108536k() {
        return this.textToSpeech.getEngines();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m108537p() {
        if (!this.statusSuccess) {
            return false;
        }
        Boolean bool = (Boolean) m108532r(new Function0() { // from class: com.kursx.smartbook.shared.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TTS.m108525g(this.f118325b);
            }
        });
        return bool != null ? bool.booleanValue() : false;
    }

    /* JADX INFO: renamed from: q */
    public final void m108538q() {
        this.localeLang = null;
    }

    /* JADX INFO: renamed from: s */
    public final void m108539s(String message) {
        Intrinsics.m151744j(message, "message");
        if (this.showToasts) {
            Toast.makeText(this.context, message, 1).show();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m108540t(String text, UtteranceProgressListener listener, String language, Router router, int speed) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(router, "router");
        if (this.statusSuccess) {
            m108533v(this, text, language, speed, null, router, 8, null);
            this.textToSpeech.setOnUtteranceProgressListener(listener);
            return;
        }
        m108539s("initialization error " + this.initialized);
    }

    /* JADX INFO: renamed from: u */
    public final void m108541u(final String text, final String lang, final int speed, final UtteranceProgressListener listener, Router router) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(lang, "lang");
        if (router != null && this.textToSpeech.getEngines().isEmpty()) {
            Router.DefaultImpls.m108935d(router, Router.BottomSheet.Pronunciation.f118303a, null, 2, null);
            return;
        }
        if (this.statusSuccess) {
            m108532r(new Function0() { // from class: com.kursx.smartbook.shared.u0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TTS.m108534w(this.f118330b, speed, lang, text, listener);
                }
            });
            return;
        }
        m108539s("initialization error " + this.initialized);
    }

    /* JADX INFO: renamed from: x */
    public final void m108542x() {
        if (this.statusSuccess && this.textToSpeech.isSpeaking()) {
            this.textToSpeech.stop();
            this.textToSpeech.setOnUtteranceProgressListener(null);
        }
    }

    /* JADX INFO: renamed from: y */
    public final Voice m108543y() {
        return this.textToSpeech.getVoice();
    }

    /* JADX INFO: renamed from: z */
    public final Set m108544z() {
        Set set = !ExtensionsKt.m108736h() ? (Set) m108532r(new Function0() { // from class: com.kursx.smartbook.shared.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TTS.m108518A(this.f118329b);
            }
        }) : null;
        return set == null ? SetsKt.m151242e() : set;
    }
}
