package androidx.compose.p005ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.p005ui.text.TextRange;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.emoji2.text.EmojiCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "i", "(Landroid/view/inputmethod/EditorInfo;)V", "Landroidx/compose/ui/text/input/ImeOptions;", "imeOptions", "Landroidx/compose/ui/text/input/TextFieldValue;", "textFieldValue", "h", "(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/ui/text/input/TextFieldValue;)V", "Landroid/view/Choreographer;", "Ljava/util/concurrent/Executor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;", "", "bits", "flag", "", "g", "(II)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextInputServiceAndroid_androidKt {
    /* JADX INFO: renamed from: d */
    public static final Executor m23153d(final Choreographer choreographer) {
        return new Executor() { // from class: androidx.compose.ui.text.input.h
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                TextInputServiceAndroid_androidKt.m23154e(choreographer, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m23154e(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.i
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j3) {
                TextInputServiceAndroid_androidKt.m23155f(runnable, j3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m23155f(Runnable runnable, long j3) {
        runnable.run();
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m23156g(int i3, int i4) {
        return (i3 & i4) == i4;
    }

    /* JADX INFO: renamed from: h */
    public static final void m23157h(EditorInfo editorInfo, ImeOptions imeOptions, TextFieldValue textFieldValue) {
        String privateImeOptions;
        int imeAction = imeOptions.getImeAction();
        ImeAction.Companion companion = ImeAction.INSTANCE;
        int i3 = 6;
        if (ImeAction.m23008m(imeAction, companion.m23012a())) {
            if (!imeOptions.getSingleLine()) {
                i3 = 0;
            }
        } else if (ImeAction.m23008m(imeAction, companion.m23016e())) {
            i3 = 1;
        } else if (ImeAction.m23008m(imeAction, companion.m23014c())) {
            i3 = 2;
        } else if (ImeAction.m23008m(imeAction, companion.m23015d())) {
            i3 = 5;
        } else if (ImeAction.m23008m(imeAction, companion.m23017f())) {
            i3 = 7;
        } else if (ImeAction.m23008m(imeAction, companion.m23018g())) {
            i3 = 3;
        } else if (ImeAction.m23008m(imeAction, companion.m23019h())) {
            i3 = 4;
        } else if (!ImeAction.m23008m(imeAction, companion.m23013b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i3;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        int keyboardType = imeOptions.getKeyboardType();
        KeyboardType.Companion companion2 = KeyboardType.INSTANCE;
        if (KeyboardType.m23075n(keyboardType, companion2.m23086h())) {
            editorInfo.inputType = 1;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23079a())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23082d())) {
            editorInfo.inputType = 2;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23085g())) {
            editorInfo.inputType = 3;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23088j())) {
            editorInfo.inputType = 17;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23081c())) {
            editorInfo.inputType = 33;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23084f())) {
            editorInfo.inputType = TsExtractor.TS_STREAM_TYPE_AC3;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23083e())) {
            editorInfo.inputType = 18;
        } else {
            if (!KeyboardType.m23075n(keyboardType, companion2.m23080b())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!imeOptions.getSingleLine() && m23156g(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (ImeAction.m23008m(imeOptions.getImeAction(), companion.m23012a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (m23156g(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            KeyboardCapitalization.Companion companion3 = KeyboardCapitalization.INSTANCE;
            if (KeyboardCapitalization.m23053i(capitalization, companion3.m23057a())) {
                editorInfo.inputType |= 4096;
            } else if (KeyboardCapitalization.m23053i(capitalization, companion3.m23061e())) {
                editorInfo.inputType |= Segment.SIZE;
            } else if (KeyboardCapitalization.m23053i(capitalization, companion3.m23059c())) {
                editorInfo.inputType |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = TextRange.m22395n(textFieldValue.getSelection());
        editorInfo.initialSelEnd = TextRange.m22390i(textFieldValue.getSelection());
        EditorInfoCompat.m28555f(editorInfo, textFieldValue.m23114i());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m23158i(EditorInfo editorInfo) {
        if (EmojiCompat.m30420k()) {
            EmojiCompat.m30416c().m30437x(editorInfo);
        }
    }
}
