package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.ImeOptions;
import androidx.compose.p005ui.text.input.KeyboardCapitalization;
import androidx.compose.p005ui.text.input.KeyboardType;
import androidx.compose.p005ui.text.input.PlatformImeOptions;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a@\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m150671d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "text", "Landroidx/compose/ui/text/TextRange;", "selection", "Landroidx/compose/ui/text/input/ImeOptions;", "imeOptions", "", "", "contentMimeTypes", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/ImeOptions;[Ljava/lang/String;)V", "", "bits", "flag", "", "a", "(II)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EditorInfo_androidKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m7676a(int i3, int i4) {
        return (i3 & i4) == i4;
    }

    /* JADX INFO: renamed from: b */
    public static final void m7677b(EditorInfo editorInfo, CharSequence charSequence, long j3, ImeOptions imeOptions, String[] strArr) {
        String privateImeOptions;
        int imeAction = imeOptions.getImeAction();
        ImeAction.Companion companion = ImeAction.INSTANCE;
        int i3 = 3;
        int i4 = 6;
        if (ImeAction.m23008m(imeAction, companion.m23012a())) {
            if (!imeOptions.getSingleLine()) {
                i4 = 0;
            }
        } else if (ImeAction.m23008m(imeAction, companion.m23016e())) {
            i4 = 1;
        } else if (ImeAction.m23008m(imeAction, companion.m23014c())) {
            i4 = 2;
        } else if (ImeAction.m23008m(imeAction, companion.m23015d())) {
            i4 = 5;
        } else if (ImeAction.m23008m(imeAction, companion.m23017f())) {
            i4 = 7;
        } else if (ImeAction.m23008m(imeAction, companion.m23018g())) {
            i4 = 3;
        } else if (ImeAction.m23008m(imeAction, companion.m23019h())) {
            i4 = 4;
        } else if (!ImeAction.m23008m(imeAction, companion.m23013b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i4;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleListHelper.f10791a.m7819a(editorInfo, imeOptions.getHintLocales());
        }
        int keyboardType = imeOptions.getKeyboardType();
        KeyboardType.Companion companion2 = KeyboardType.INSTANCE;
        if (KeyboardType.m23075n(keyboardType, companion2.m23086h())) {
            i3 = 1;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23079a())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i3 = 1;
        } else if (KeyboardType.m23075n(keyboardType, companion2.m23082d())) {
            i3 = 2;
        } else if (!KeyboardType.m23075n(keyboardType, companion2.m23085g())) {
            if (KeyboardType.m23075n(keyboardType, companion2.m23088j())) {
                i3 = 17;
            } else if (KeyboardType.m23075n(keyboardType, companion2.m23081c())) {
                i3 = 33;
            } else if (KeyboardType.m23075n(keyboardType, companion2.m23084f())) {
                i3 = TsExtractor.TS_STREAM_TYPE_AC3;
            } else if (KeyboardType.m23075n(keyboardType, companion2.m23083e())) {
                i3 = 18;
            } else {
                if (!KeyboardType.m23075n(keyboardType, companion2.m23080b())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i3 = 8194;
            }
        }
        editorInfo.inputType = i3;
        if (!imeOptions.getSingleLine() && m7676a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (ImeAction.m23008m(imeOptions.getImeAction(), companion.m23012a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (m7676a(editorInfo.inputType, 1)) {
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
        editorInfo.initialSelStart = TextRange.m22395n(j3);
        editorInfo.initialSelEnd = TextRange.m22390i(j3);
        EditorInfoCompat.m28555f(editorInfo, charSequence);
        if (strArr != null) {
            EditorInfoCompat.m28553d(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!StylusHandwriting_androidKt.m7446a() || KeyboardType.m23075n(imeOptions.getKeyboardType(), companion2.m23084f()) || KeyboardType.m23075n(imeOptions.getKeyboardType(), companion2.m23083e())) {
            EditorInfoCompat.m28556g(editorInfo, false);
        } else {
            EditorInfoCompat.m28556g(editorInfo, true);
            EditorInfoApi34.f10724a.m7675a(editorInfo);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m7678c(EditorInfo editorInfo, CharSequence charSequence, long j3, ImeOptions imeOptions, String[] strArr, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            strArr = null;
        }
        m7677b(editorInfo, charSequence, j3, imeOptions, strArr);
    }
}
