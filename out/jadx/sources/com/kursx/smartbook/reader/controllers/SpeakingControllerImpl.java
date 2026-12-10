package com.kursx.smartbook.reader.controllers;

import android.speech.tts.Voice;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.interfaces.OnSpeechListener;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JO\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J;\u0010#\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b)\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b'\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006I²\u0006\u0014\u0010\"\u001a\n H*\u0004\u0018\u00010!0!8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/SpeakingControllerImpl;", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "sourceLanguage", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;Lcom/kursx/smartbook/shared/TTS;Landroidx/recyclerview/widget/RecyclerView;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "", "resumedShiftPosition", "text", "language", "absolutePosition", "Lcom/kursx/smartbook/reader/controllers/SpeakingController$Type;", "type", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "speed", "", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/prefs/PronunciationPreferences;ILjava/lang/String;Ljava/lang/String;ILcom/kursx/smartbook/reader/controllers/SpeakingController$Type;Lkotlinx/coroutines/CoroutineScope;I)V", "Landroid/speech/tts/Voice;", "voice", "c", "(ILcom/kursx/smartbook/reader/controllers/SpeakingController$Type;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Landroid/speech/tts/Voice;)V", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "()V", "a", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "o", "()Ljava/lang/String;", "Lcom/kursx/smartbook/shared/TTS;", "()Lcom/kursx/smartbook/shared/TTS;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/recyclerview/widget/RecyclerView;", "e", "Lcom/kursx/smartbook/shared/routing/Router;", "f", "Lcom/kursx/smartbook/translation/TranslationManager;", "g", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;", "h", "Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;", "pausedSpeakingPosition", "Lkotlinx/coroutines/flow/MutableStateFlow;", "i", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_speakingPosition", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "speakingPosition", "", C13832nb.f102296q, "()F", "delay", "kotlin.jvm.PlatformType", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SpeakingControllerImpl implements SpeakingController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String sourceLanguage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RecyclerView recyclerView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private SpeakingPosition pausedSpeakingPosition;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableStateFlow _speakingPosition;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StateFlow speakingPosition;

    public SpeakingControllerImpl(Preferences prefs, String sourceLanguage, TTS tts, RecyclerView recyclerView, Router router, TranslationManager translationManager, PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(sourceLanguage, "sourceLanguage");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(recyclerView, "recyclerView");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        this.prefs = prefs;
        this.sourceLanguage = sourceLanguage;
        this.tts = tts;
        this.recyclerView = recyclerView;
        this.router = router;
        this.translationManager = translationManager;
        this.purchasesChecker = purchasesChecker;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this._speakingPosition = mutableStateFlowM159308a;
        this.speakingPosition = FlowKt.m159099c(mutableStateFlowM159308a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final float m105377n() {
        return Float.parseFloat(this.prefs.m104947h(SBKey.SETTINGS_PRONUNCIATIONS_DELAY.f112694c, "0"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m105378p(final PronunciationPreferences pronunciationPreferences, final int resumedShiftPosition, String text, String language, final int absolutePosition, final SpeakingController.Type type, final CoroutineScope coroutineScope, int speed) {
        final Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SpeakingControllerImpl.m105379q(this.f113285b);
            }
        });
        getTts().m108540t(text, new OnSpeechListener() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2
            @Override // com.kursx.smartbook.shared.interfaces.OnSpeechListener, android.speech.tts.UtteranceProgressListener
            public void onDone(String utteranceId) {
                Intrinsics.m151744j(utteranceId, "utteranceId");
                this.f113217a._speakingPosition.setValue(null);
                CoroutineScope coroutineScope2 = coroutineScope;
                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new SpeakingControllerImpl$play$2$onDone$1(pronunciationPreferences, this.f113217a, absolutePosition, coroutineScope2, type, null), 3, null);
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onRangeStart(String utteranceId, int start, int end, int frame) {
                SpeakingPosition speakingPositionM105400b;
                MutableStateFlow mutableStateFlow = this.f113217a._speakingPosition;
                SpeakingPosition speakingPosition = (SpeakingPosition) this.f113217a._speakingPosition.getValue();
                if (speakingPosition != null) {
                    int i3 = resumedShiftPosition;
                    speakingPositionM105400b = SpeakingPosition.m105400b(speakingPosition, 0, 0, null, i3 + start, i3 + end, SpeakingControllerImpl.m105380r(lazyB), 7, null);
                } else {
                    speakingPositionM105400b = null;
                }
                mutableStateFlow.setValue(speakingPositionM105400b);
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onStop(String utteranceId, boolean interrupted) {
                this.f113217a._speakingPosition.setValue(null);
            }
        }, language, this.router, speed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Voice m105379q(SpeakingControllerImpl speakingControllerImpl) {
        return speakingControllerImpl.getTts().m108543y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Voice m105380r(Lazy lazy) {
        return (Voice) lazy.getValue();
    }

    @Override // com.kursx.smartbook.reader.controllers.SpeakingController
    /* JADX INFO: renamed from: a, reason: from getter */
    public StateFlow getSpeakingPosition() {
        return this.speakingPosition;
    }

    @Override // com.kursx.smartbook.reader.controllers.SpeakingController
    /* JADX INFO: renamed from: b, reason: from getter */
    public TTS getTts() {
        return this.tts;
    }

    @Override // com.kursx.smartbook.reader.controllers.SpeakingController
    /* JADX INFO: renamed from: c */
    public void mo105364c(int absolutePosition, SpeakingController.Type type, CoroutineScope coroutineScope, String text, Voice voice) {
        SpeakingPosition speakingPosition;
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        RecyclerView.Adapter adapter = this.recyclerView.getAdapter();
        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.kursx.smartbook.reader.adapter.ReaderAdapter<*>");
        ReaderAdapter readerAdapter = (ReaderAdapter) adapter;
        PronunciationPreferences pronunciationPreferences = new PronunciationPreferences(this.prefs, readerAdapter.getReaderUIState().getChapterModel().getBookEntity().getFilename());
        if (absolutePosition >= readerAdapter.m105236u()) {
            this._speakingPosition.setValue(null);
            return;
        }
        if (getTts().m108537p() && (speakingPosition = (SpeakingPosition) this._speakingPosition.getValue()) != null && speakingPosition.getAbsolutePosition() == absolutePosition) {
            SpeakingPosition speakingPosition2 = (SpeakingPosition) this._speakingPosition.getValue();
            if ((speakingPosition2 != null ? speakingPosition2.getType() : null) == type) {
                pause();
                return;
            }
        }
        getTts().m108542x();
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new SpeakingControllerImpl$play$1(this, absolutePosition, type, pronunciationPreferences, text, readerAdapter, coroutineScope, null), 3, null);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    @Override // com.kursx.smartbook.reader.controllers.SpeakingController
    public void pause() {
        getTts().m108542x();
        this.pausedSpeakingPosition = (SpeakingPosition) this._speakingPosition.getValue();
        this._speakingPosition.setValue(null);
    }
}
