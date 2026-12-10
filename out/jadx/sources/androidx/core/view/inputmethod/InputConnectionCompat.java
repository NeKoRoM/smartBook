package androidx.core.view.inputmethod;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class InputConnectionCompat {

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api25Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m28566a(InputConnection inputConnection, InputContentInfo inputContentInfo, int i3, Bundle bundle) {
            return inputConnection.commitContent(inputContentInfo, i3, bundle);
        }
    }

    public interface OnCommitContentListener {
        /* JADX INFO: renamed from: a */
        boolean mo7861a(InputContentInfoCompat inputContentInfoCompat, int i3, Bundle bundle);
    }

    /* JADX INFO: renamed from: b */
    private static OnCommitContentListener m28561b(final View view) {
        Preconditions.m27670h(view);
        return new OnCommitContentListener() { // from class: androidx.core.view.inputmethod.c
            @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
            /* JADX INFO: renamed from: a */
            public final boolean mo7861a(InputContentInfoCompat inputContentInfoCompat, int i3, Bundle bundle) {
                return InputConnectionCompat.m28565f(view, inputContentInfoCompat, i3, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static InputConnection m28562c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return m28563d(inputConnection, editorInfo, m28561b(view));
    }

    /* JADX INFO: renamed from: d */
    public static InputConnection m28563d(InputConnection inputConnection, EditorInfo editorInfo, final OnCommitContentListener onCommitContentListener) {
        ObjectsCompat.m27657d(inputConnection, "inputConnection must be non-null");
        ObjectsCompat.m27657d(editorInfo, "editorInfo must be non-null");
        ObjectsCompat.m27657d(onCommitContentListener, "onCommitContentListener must be non-null");
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 25) {
            return new InputConnectionWrapper(inputConnection, z2) { // from class: androidx.core.view.inputmethod.InputConnectionCompat.1
                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
                    if (onCommitContentListener.mo7861a(InputContentInfoCompat.m28567f(inputContentInfo), i3, bundle)) {
                        return true;
                    }
                    return super.commitContent(inputContentInfo, i3, bundle);
                }
            };
        }
        return EditorInfoCompat.m28550a(editorInfo).length == 0 ? inputConnection : new InputConnectionWrapper(inputConnection, z2) { // from class: androidx.core.view.inputmethod.InputConnectionCompat.2
            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean performPrivateCommand(String str, Bundle bundle) {
                if (InputConnectionCompat.m28564e(str, bundle, onCommitContentListener)) {
                    return true;
                }
                return super.performPrivateCommand(str, bundle);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: e */
    static boolean m28564e(String str, Bundle bundle, OnCommitContentListener onCommitContentListener) throws Throwable {
        boolean z2;
        ResultReceiver resultReceiver;
        ?? Mo7861a = 0;
        Mo7861a = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
            z2 = false;
        } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                return false;
            }
            z2 = true;
        }
        try {
            ResultReceiver resultReceiver2 = (ResultReceiver) bundle.getParcelable(z2 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
            try {
                Uri uri = (Uri) bundle.getParcelable(z2 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z2 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                Uri uri2 = (Uri) bundle.getParcelable(z2 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                int i3 = bundle.getInt(z2 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                Bundle bundle2 = (Bundle) bundle.getParcelable(z2 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                if (uri != null && clipDescription != null) {
                    Mo7861a = onCommitContentListener.mo7861a(new InputContentInfoCompat(uri, clipDescription, uri2), i3, bundle2);
                }
                if (resultReceiver2 != 0) {
                    resultReceiver2.send(Mo7861a, null);
                }
                return Mo7861a;
            } catch (Throwable th) {
                th = th;
                resultReceiver = resultReceiver2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            resultReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m28565f(View view, InputContentInfoCompat inputContentInfoCompat, int i3, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i3 & 1) != 0) {
            try {
                inputContentInfoCompat.m28571d();
                Parcelable parcelable = (Parcelable) inputContentInfoCompat.m28572e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e3) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e3);
                return false;
            }
        }
        return ViewCompat.m27936l0(view, new ContentInfoCompat.Builder(new ClipData(inputContentInfoCompat.m28569b(), new ClipData.Item(inputContentInfoCompat.m28568a())), 2).m27713d(inputContentInfoCompat.m28570c()).m27711b(bundle).m27710a()) == null;
    }
}
