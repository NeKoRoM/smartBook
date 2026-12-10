package com.kursx.smartbook.translation.picker;

import android.content.Context;
import com.json.C12918ad;
import com.json.C13474fc;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.mvp.BasePresenter;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.fragment.AiTranslatorFragment;
import com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment;
import com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment;
import com.kursx.smartbook.translation.fragment.ReversoTranslationFragment;
import com.kursx.smartbook.translation.fragment.TextTranslatorFragment;
import com.kursx.smartbook.translation.fragment.TranslationFragment;
import com.kursx.smartbook.translation.fragment.YandexTranslationFragment;
import com.kursx.smartbook.translation.picker.TranslationMvpView;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 5*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u00016B)\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJQ\u0010'\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/translation/picker/TranslationPresenter;", "Lcom/kursx/smartbook/translation/picker/TranslationMvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/smartbook/translation/picker/TranslationMvpPresenter;", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "text", C12918ad.f95477p, C13474fc.c.f100190b, "", "B", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/server/ServerTranslation;", "translation", "", "reader", "Lcom/kursx/smartbook/entities/Direction;", "direction", "z", "(Lcom/kursx/smartbook/server/ServerTranslation;ZLcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "lifecycleScope", "Landroid/content/Context;", "context", "word", "Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;", "holder", "Lcom/kursx/smartbook/entities/Translator;", "translator", "A", "(Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;Lcom/kursx/smartbook/entities/Translator;ZLcom/kursx/smartbook/entities/Direction;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/TTS;", "c", "Lcom/kursx/smartbook/translation/TranslationManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/routing/Router;", "e", "Lcom/kursx/smartbook/prefs/Preferences;", "Lkotlinx/coroutines/Job;", "f", "Lkotlinx/coroutines/Job;", "currentTranslationJob", "g", "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationPresenter<V extends TranslationMvpView> extends BasePresenter<V> implements TranslationMvpPresenter<V> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Job currentTranslationJob;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/translation/picker/TranslationPresenter$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/server/ServerTranslation;", "translation", "", "reader", "Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "a", "(Lcom/kursx/smartbook/server/ServerTranslation;Z)Lcom/kursx/smartbook/translation/fragment/TranslationFragment;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f120611a;

            static {
                int[] iArr = new int[WordTranslator.values().length];
                try {
                    iArr[WordTranslator.YandexWord.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WordTranslator.Reverso.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WordTranslator.Oxford.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WordTranslator.GoogleWord.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WordTranslator.ChatGpt.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WordTranslator.Gemini.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WordTranslator.Meta.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WordTranslator.Mistral.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WordTranslator.Claude.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                f120611a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TranslationFragment m110544a(ServerTranslation translation, boolean reader) {
            Intrinsics.m151744j(translation, "translation");
            Translator translatorM102627a = Translator.INSTANCE.m102627a(translation.getTranslator());
            if (!(translatorM102627a instanceof WordTranslator)) {
                return TextTranslatorFragment.INSTANCE.m110399a(!reader);
            }
            switch (WhenMappings.f120611a[((WordTranslator) translatorM102627a).ordinal()]) {
                case 1:
                    return new YandexTranslationFragment();
                case 2:
                    return new ReversoTranslationFragment();
                case 3:
                    return new OxfordTranslatorFragment();
                case 4:
                    return new GoogleWordTranslationFragment();
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return new AiTranslatorFragment();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public TranslationPresenter(TTS tts, TranslationManager translationManager, Router router, Preferences prefs) {
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(prefs, "prefs");
        this.tts = tts;
        this.translationManager = translationManager;
        this.router = router;
        this.prefs = prefs;
    }

    /* JADX INFO: renamed from: A */
    public void m110541A(CoroutineScope lifecycleScope, Context context, String word, String lang, BottomTranslatorHolder holder, Translator translator, boolean reader, Direction direction) {
        Intrinsics.m151744j(lifecycleScope, "lifecycleScope");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction, "direction");
        Job job = this.currentTranslationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.currentTranslationJob = BuildersKt__Builders_commonKt.m158294d(lifecycleScope, null, null, new TranslationPresenter$showNextTranslatorResponse$1(holder, this, translator, word, direction, reader, null), 3, null);
    }

    /* JADX INFO: renamed from: B */
    public void m110542B(String text, String lang, String fileName) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(lang, "lang");
        this.tts.m108542x();
        TTS.m108533v(this.tts, text, lang, new PronunciationPreferences(this.prefs, fileName).m104983q(), null, this.router, 8, null);
    }

    /* JADX INFO: renamed from: z */
    public Object m110543z(ServerTranslation serverTranslation, boolean z2, Direction direction, Continuation continuation) {
        Object objMo110536f = ((TranslationMvpView) mo108887s()).mo110536f(serverTranslation, direction, continuation);
        return objMo110536f == IntrinsicsKt.m151432f() ? objMo110536f : Unit.f175455a;
    }
}
