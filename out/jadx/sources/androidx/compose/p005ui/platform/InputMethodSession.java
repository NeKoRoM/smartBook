package androidx.compose.p005ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p005ui.text.input.NullableInputConnectionWrapper;
import androidx.compose.p005ui.text.input.NullableInputConnectionWrapper_androidKt;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R,\u0010\u001b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00190\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010 ¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/platform/InputMethodSession;", "", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;", "request", "Lkotlin/Function0;", "", "onAllConnectionsClosed", "<init>", "(Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "c", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "a", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Object;", "lock", "Landroidx/compose/runtime/collection/MutableVector;", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "Landroidx/compose/ui/node/WeakReference;", "Landroidx/compose/runtime/collection/MutableVector;", "connections", "", "e", "Z", "disposed", "()Z", "isActive", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class InputMethodSession {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PlatformTextInputMethodRequest request;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 onAllConnectionsClosed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private MutableVector connections = new MutableVector(new WeakReference[16], 0);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean disposed;

    public InputMethodSession(PlatformTextInputMethodRequest platformTextInputMethodRequest, Function0 function0) {
        this.request = platformTextInputMethodRequest;
        this.onAllConnectionsClosed = function0;
    }

    /* JADX INFO: renamed from: c */
    public final InputConnection m21295c(EditorInfo outAttrs) {
        synchronized (this.lock) {
            if (this.disposed) {
                return null;
            }
            NullableInputConnectionWrapper nullableInputConnectionWrapperM23092a = NullableInputConnectionWrapper_androidKt.m23092a(this.request.mo7809a(outAttrs), new Function1<NullableInputConnectionWrapper, Unit>() { // from class: androidx.compose.ui.platform.InputMethodSession$createInputConnection$1$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m21298b(NullableInputConnectionWrapper nullableInputConnectionWrapper) {
                    int i3;
                    nullableInputConnectionWrapper.mo23089a();
                    MutableVector mutableVector = this.f29154g.connections;
                    int size = mutableVector.getSize();
                    if (size <= 0) {
                        i3 = -1;
                        break;
                    }
                    Object[] content = mutableVector.getContent();
                    i3 = 0;
                    while (!Intrinsics.m151739e((WeakReference) content[i3], nullableInputConnectionWrapper)) {
                        i3++;
                        if (i3 >= size) {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 >= 0) {
                        this.f29154g.connections.m16079v(i3);
                    }
                    if (this.f29154g.connections.m16073p()) {
                        this.f29154g.onAllConnectionsClosed.invoke();
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21298b((NullableInputConnectionWrapper) obj);
                    return Unit.f175455a;
                }
            });
            this.connections.m16059b(new WeakReference(nullableInputConnectionWrapperM23092a));
            return nullableInputConnectionWrapperM23092a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m21296d() {
        synchronized (this.lock) {
            try {
                this.disposed = true;
                MutableVector mutableVector = this.connections;
                int size = mutableVector.getSize();
                if (size > 0) {
                    Object[] content = mutableVector.getContent();
                    int i3 = 0;
                    do {
                        NullableInputConnectionWrapper nullableInputConnectionWrapper = (NullableInputConnectionWrapper) ((WeakReference) content[i3]).get();
                        if (nullableInputConnectionWrapper != null) {
                            nullableInputConnectionWrapper.mo23089a();
                        }
                        i3++;
                    } while (i3 < size);
                }
                this.connections.m16065h();
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m21297e() {
        return !this.disposed;
    }
}
