package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/EditorInfoApi34;", "", "<init>", "()V", "Landroid/view/inputmethod/EditorInfo;", "editorInfo", "", "a", "(Landroid/view/inputmethod/EditorInfo;)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class EditorInfoApi34 {

    /* JADX INFO: renamed from: a */
    public static final EditorInfoApi34 f10724a = new EditorInfoApi34();

    private EditorInfoApi34() {
    }

    @DoNotInline
    /* JADX INFO: renamed from: a */
    public final void m7675a(@NotNull EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(CollectionsKt.m151045q(AbstractC0917q.m8122a(), AbstractC0945u.m8335a(), AbstractC0919r.m8124a(), AbstractC0921s.m8126a(), AbstractC0947v.m8367a(), AbstractC0949w.m8369a(), AbstractC0951x.m8371a()));
        editorInfo.setSupportedHandwritingGesturePreviews(SetsKt.m151246i(AbstractC0917q.m8122a(), AbstractC0945u.m8335a(), AbstractC0919r.m8124a(), AbstractC0921s.m8126a()));
    }
}
