package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.p005ui.platform.PlatformTextInputMethodRequest;
import androidx.compose.p005ui.platform.PlatformTextInputSession;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.ImeOptions;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", m151441f = "AndroidTextInputSession.android.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class C0848x52e23850 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {

    /* JADX INFO: renamed from: l */
    int f10643l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f10644m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutableSharedFlow f10645n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TransformedTextFieldState f10646o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TextLayoutState f10647p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ComposeInputMethodManager f10648q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ PlatformTextInputSession f10649r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ ImeOptions f10650s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ ReceiveContentConfiguration f10651t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Function1 f10652u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ ViewConfiguration f10653v;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", m151441f = "AndroidTextInputSession.android.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST}, m151443m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f10654l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ TransformedTextFieldState f10655m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ComposeInputMethodManager f10656n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TransformedTextFieldState transformedTextFieldState, ComposeInputMethodManager composeInputMethodManager, Continuation continuation) {
            super(2, continuation);
            this.f10655m = transformedTextFieldState;
            this.f10656n = composeInputMethodManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final void m7579i(ComposeInputMethodManager composeInputMethodManager, TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, boolean z2) {
            long selection = textFieldCharSequence.getSelection();
            long selection2 = textFieldCharSequence2.getSelection();
            TextRange composition = textFieldCharSequence.getComposition();
            TextRange composition2 = textFieldCharSequence2.getComposition();
            if (z2 && textFieldCharSequence.getComposition() != null && !textFieldCharSequence.m7470a(textFieldCharSequence2)) {
                composeInputMethodManager.mo7614b();
            } else {
                if (TextRange.m22388g(selection, selection2) && Intrinsics.m151739e(composition, composition2)) {
                    return;
                }
                composeInputMethodManager.mo7613a(TextRange.m22393l(selection2), TextRange.m22392k(selection2), composition2 != null ? TextRange.m22393l(composition2.getPackedValue()) : -1, composition2 != null ? TextRange.m22392k(composition2.getPackedValue()) : -1);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.f10655m, this.f10656n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f10654l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                TransformedTextFieldState transformedTextFieldState = this.f10655m;
                final ComposeInputMethodManager composeInputMethodManager = this.f10656n;
                TextFieldState.NotifyImeListener notifyImeListener = new TextFieldState.NotifyImeListener() { // from class: androidx.compose.foundation.text.input.internal.b
                    @Override // androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener
                    /* JADX INFO: renamed from: a */
                    public final void mo7502a(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, boolean z2) {
                        C0848x52e23850.AnonymousClass1.m7579i(composeInputMethodManager, textFieldCharSequence, textFieldCharSequence2, z2);
                    }
                };
                this.f10654l = 1;
                if (transformedTextFieldState.m8056g(notifyImeListener, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0848x52e23850(MutableSharedFlow mutableSharedFlow, TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, ComposeInputMethodManager composeInputMethodManager, PlatformTextInputSession platformTextInputSession, ImeOptions imeOptions, ReceiveContentConfiguration receiveContentConfiguration, Function1 function1, ViewConfiguration viewConfiguration, Continuation continuation) {
        super(2, continuation);
        this.f10645n = mutableSharedFlow;
        this.f10646o = transformedTextFieldState;
        this.f10647p = textLayoutState;
        this.f10648q = composeInputMethodManager;
        this.f10649r = platformTextInputSession;
        this.f10650s = imeOptions;
        this.f10651t = receiveContentConfiguration;
        this.f10652u = function1;
        this.f10653v = viewConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final InputConnection m7577i(final TransformedTextFieldState transformedTextFieldState, ImeOptions imeOptions, final ReceiveContentConfiguration receiveContentConfiguration, final ComposeInputMethodManager composeInputMethodManager, final Function1 function1, final CursorAnchorInfoController cursorAnchorInfoController, final TextLayoutState textLayoutState, final ViewConfiguration viewConfiguration, EditorInfo editorInfo) {
        AndroidTextInputSession_androidKt.m7573c(null, new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "createInputConnection(value=\"" + ((Object) transformedTextFieldState.m8061l()) + "\")";
            }
        }, 1, null);
        TextInputSession textInputSession = new TextInputSession() { // from class: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1
            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            /* JADX INFO: renamed from: a */
            public TextFieldCharSequence mo7583a() {
                return transformedTextFieldState.m8061l();
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            /* JADX INFO: renamed from: b */
            public void mo7584b(int imeAction) {
                Function1 function2 = function1;
                if (function2 != null) {
                    function2.invoke(ImeAction.m23005j(imeAction));
                }
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            /* JADX INFO: renamed from: c */
            public void mo7585c(Function1 block) {
                TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                TextFieldState textFieldState = transformedTextFieldState2.textFieldState;
                InputTransformation inputTransformation = transformedTextFieldState2.inputTransformation;
                TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                textFieldState.getMainBuffer().getChangeTracker().m7599e();
                block.invoke(textFieldState.getMainBuffer());
                textFieldState.m7487d(inputTransformation, false, textFieldEditUndoBehavior);
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            /* JADX INFO: renamed from: d */
            public int mo7586d(HandwritingGesture gesture) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return HandwritingGestureApi34.f10729a.m7723m(transformedTextFieldState, gesture, textLayoutState, viewConfiguration);
                }
                return 2;
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            /* JADX INFO: renamed from: e */
            public boolean mo7587e(TransferableContent transferableContent) {
                ReceiveContentConfiguration receiveContentConfiguration2 = receiveContentConfiguration;
                if (receiveContentConfiguration2 != null) {
                    return receiveContentConfiguration2.m4296b(transferableContent);
                }
                return false;
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            public boolean previewHandwritingGesture(PreviewableHandwritingGesture gesture, CancellationSignal cancellationSignal) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return HandwritingGestureApi34.f10729a.m7721E(transformedTextFieldState, gesture, textLayoutState, cancellationSignal);
                }
                return false;
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            public void requestCursorUpdates(int cursorUpdateMode) {
                cursorAnchorInfoController.m7634d(cursorUpdateMode);
            }

            @Override // androidx.compose.foundation.text.input.internal.TextInputSession
            public void sendKeyEvent(KeyEvent keyEvent) {
                composeInputMethodManager.sendKeyEvent(keyEvent);
            }
        };
        EditorInfo_androidKt.m7677b(editorInfo, transformedTextFieldState.m8061l(), transformedTextFieldState.m8061l().getSelection(), imeOptions, receiveContentConfiguration != null ? AndroidTextInputSession_androidKt.f10638a : null);
        return new StatelessInputConnection(textInputSession, editorInfo);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0848x52e23850 c0848x52e23850 = new C0848x52e23850(this.f10645n, this.f10646o, this.f10647p, this.f10648q, this.f10649r, this.f10650s, this.f10651t, this.f10652u, this.f10653v, continuation);
        c0848x52e23850.f10644m = obj;
        return c0848x52e23850;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C0848x52e23850) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10643l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f10644m;
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.f10646o, this.f10648q, null), 1, null);
            MutableSharedFlow mutableSharedFlow = this.f10645n;
            if (mutableSharedFlow != null) {
                BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C0849x2b7eadeb(mutableSharedFlow, this.f10648q, null), 3, null);
            }
            final CursorAnchorInfoController cursorAnchorInfoController = new CursorAnchorInfoController(this.f10646o, this.f10647p, this.f10648q, coroutineScope);
            PlatformTextInputSession platformTextInputSession = this.f10649r;
            final TransformedTextFieldState transformedTextFieldState = this.f10646o;
            final ImeOptions imeOptions = this.f10650s;
            final ReceiveContentConfiguration receiveContentConfiguration = this.f10651t;
            final ComposeInputMethodManager composeInputMethodManager = this.f10648q;
            final Function1 function1 = this.f10652u;
            final TextLayoutState textLayoutState = this.f10647p;
            final ViewConfiguration viewConfiguration = this.f10653v;
            PlatformTextInputMethodRequest platformTextInputMethodRequest = new PlatformTextInputMethodRequest() { // from class: androidx.compose.foundation.text.input.internal.a
                @Override // androidx.compose.p005ui.platform.PlatformTextInputMethodRequest
                /* JADX INFO: renamed from: a */
                public final InputConnection mo7809a(EditorInfo editorInfo) {
                    return C0848x52e23850.m7577i(transformedTextFieldState, imeOptions, receiveContentConfiguration, composeInputMethodManager, function1, cursorAnchorInfoController, textLayoutState, viewConfiguration, editorInfo);
                }
            };
            this.f10643l = 1;
            if (platformTextInputSession.mo21100a(platformTextInputMethodRequest, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
