package com.kursx.smartbook.reader.controllers;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$1", m151441f = "SpeakingControllerImpl.kt", m151442l = {98}, m151443m = "invokeSuspend")
final class SpeakingControllerImpl$play$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f113205l;

    /* JADX INFO: renamed from: m */
    int f113206m;

    /* JADX INFO: renamed from: n */
    int f113207n;

    /* JADX INFO: renamed from: o */
    int f113208o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SpeakingControllerImpl f113209p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f113210q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ SpeakingController.Type f113211r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ PronunciationPreferences f113212s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ String f113213t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ReaderAdapter f113214u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ CoroutineScope f113215v;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f113216a;

        static {
            int[] iArr = new int[SpeakingController.Type.values().length];
            try {
                iArr[SpeakingController.Type.Source.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeakingController.Type.SecondSource.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeakingController.Type.Translation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f113216a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakingControllerImpl$play$1(SpeakingControllerImpl speakingControllerImpl, int i3, SpeakingController.Type type, PronunciationPreferences pronunciationPreferences, String str, ReaderAdapter readerAdapter, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.f113209p = speakingControllerImpl;
        this.f113210q = i3;
        this.f113211r = type;
        this.f113212s = pronunciationPreferences;
        this.f113213t = str;
        this.f113214u = readerAdapter;
        this.f113215v = coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final String m105383i(SpeakingControllerImpl speakingControllerImpl, ReaderAdapter readerAdapter, int i3) {
        if (!speakingControllerImpl.prefs.m104949j(KeyValue.INSTANCE.m104917q())) {
            return StringsKt.m158044o1(readerAdapter.m105231o(i3)).toString();
        }
        return "\t\t\t\t" + StringsKt.m158044o1(readerAdapter.m105231o(i3)).toString();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpeakingControllerImpl$play$1(this.f113209p, this.f113210q, this.f113211r, this.f113212s, this.f113213t, this.f113214u, this.f113215v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SpeakingControllerImpl$play$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String sourceLanguage;
        String str;
        int iM104983q;
        int i3;
        String strM105228l;
        int i4;
        Object objM110145K;
        String str2;
        int i5;
        SpeakingPosition speakingPosition;
        String str3;
        int i6;
        TranslationResponse translationResponseM106111b;
        List listMo106150a;
        List listA;
        Object objF = IntrinsicsKt.m151432f();
        int i7 = this.f113208o;
        if (i7 == 0) {
            ResultKt.m150695b(obj);
            MutableStateFlow mutableStateFlow = this.f113209p._speakingPosition;
            int i8 = this.f113210q;
            mutableStateFlow.setValue(new SpeakingPosition(i8, i8, this.f113211r, 0, 0, null));
            SpeakingController.Type type = this.f113211r;
            int[] iArr = WhenMappings.f113216a;
            int i9 = iArr[type.ordinal()];
            if (i9 == 1 || i9 == 2) {
                sourceLanguage = this.f113209p.getSourceLanguage();
            } else {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                sourceLanguage = this.f113209p.prefs.m104959v();
            }
            str = sourceLanguage;
            int i10 = iArr[this.f113211r.ordinal()];
            if (i10 == 1 || i10 == 2) {
                iM104983q = this.f113212s.m104983q();
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                iM104983q = this.f113212s.m104986t();
            }
            i3 = iM104983q;
            final SpeakingControllerImpl speakingControllerImpl = this.f113209p;
            final ReaderAdapter readerAdapter = this.f113214u;
            final int i11 = this.f113210q;
            Function0 function0 = new Function0() { // from class: com.kursx.smartbook.reader.controllers.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SpeakingControllerImpl$play$1.m105383i(speakingControllerImpl, readerAdapter, i11);
                }
            };
            strM105228l = this.f113213t;
            i4 = 0;
            if (strM105228l == null) {
                int i12 = iArr[this.f113211r.ordinal()];
                if (i12 == 1 || i12 == 2) {
                    strM105228l = (String) function0.invoke();
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strM105228l = this.f113214u.m105228l(this.f113210q);
                    if (strM105228l == null || strM105228l.length() == 0) {
                        TranslationManager translationManager = this.f113209p.translationManager;
                        String str4 = (String) function0.invoke();
                        Direction directionM105659c = this.f113214u.getReaderUIState().m105659c();
                        TranslationType translationType = TranslationType.Pronunciation;
                        String strM101713r = this.f113214u.getReaderUIState().getChapterModel().getBookEntity().m101713r();
                        this.f113205l = str;
                        this.f113206m = i3;
                        this.f113207n = 0;
                        this.f113208o = 1;
                        objM110145K = translationManager.m110145K(str4, directionM105659c, translationType, (16 & 8) != 0 ? null : null, (16 & 16) != 0, (16 & 32) != 0 ? null : strM101713r, (16 & 64) != 0 ? null : null, this);
                        if (objM110145K == objF) {
                            return objF;
                        }
                        str2 = str;
                        i5 = i3;
                    }
                }
            }
            String str5 = str;
            int i13 = i3;
            speakingPosition = this.f113209p.pausedSpeakingPosition;
            if (speakingPosition == null && speakingPosition.getAbsolutePosition() == this.f113210q) {
                SpeakingPosition speakingPosition2 = this.f113209p.pausedSpeakingPosition;
                if ((speakingPosition2 != null ? speakingPosition2.getType() : null) == this.f113211r) {
                    SpeakingPosition speakingPosition3 = this.f113209p.pausedSpeakingPosition;
                    Intrinsics.m151741g(speakingPosition3);
                    int start = speakingPosition3.getStart();
                    SpeakingPosition speakingPosition4 = this.f113209p.pausedSpeakingPosition;
                    Intrinsics.m151741g(speakingPosition4);
                    String strSubstring = strM105228l.substring(speakingPosition4.getStart());
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    str3 = strSubstring;
                    i6 = start;
                } else {
                    this.f113209p.pausedSpeakingPosition = null;
                    str3 = strM105228l;
                    i6 = i4;
                }
            } else {
                this.f113209p.pausedSpeakingPosition = null;
                str3 = strM105228l;
                i6 = i4;
            }
            this.f113209p.m105378p(this.f113212s, i6, str3, str5, this.f113210q, this.f113211r, this.f113215v, i13);
            return Unit.f175455a;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i14 = this.f113207n;
        i5 = this.f113206m;
        str2 = (String) this.f113205l;
        ResultKt.m150695b(obj);
        i4 = i14;
        objM110145K = obj;
        ServerTranslation serverTranslation = (ServerTranslation) objM110145K;
        if (serverTranslation == null || (translationResponseM106111b = serverTranslation.m106111b()) == null || (listMo106150a = translationResponseM106111b.mo106150a()) == null || (listA = CollectionsKt.m151054A(listMo106150a)) == null || (strM105228l = (String) CollectionsKt.m151152w0(listA)) == null) {
            strM105228l = "";
        }
        i3 = i5;
        str = str2;
        String str6 = str;
        int i15 = i3;
        speakingPosition = this.f113209p.pausedSpeakingPosition;
        if (speakingPosition == null) {
            this.f113209p.pausedSpeakingPosition = null;
            str3 = strM105228l;
            i6 = i4;
        } else {
            this.f113209p.pausedSpeakingPosition = null;
            str3 = strM105228l;
            i6 = i4;
        }
        this.f113209p.m105378p(this.f113212s, i6, str3, str6, this.f113210q, this.f113211r, this.f113215v, i15);
        return Unit.f175455a;
    }
}
