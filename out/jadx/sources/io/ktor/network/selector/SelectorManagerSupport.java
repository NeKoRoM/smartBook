package io.ktor.network.selector;

import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\b&\u0018\u00002\u00020\u0001:\u00017B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0004¢\u0006\u0004\b \u0010!R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\"\u0010-\u001a\u00020'8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00100\u001a\u00020'8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R,\u00106\u001a\u0004\u0018\u00010\u0004*\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, m150671d2 = {"Lio/ktor/network/selector/SelectorManagerSupport;", "Lio/ktor/network/selector/SelectorManager;", "<init>", "()V", "Lio/ktor/network/selector/Selectable;", "selectable", "", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/network/selector/Selectable;)V", "Lio/ktor/network/selector/SelectInterest;", "interest", "U", "(Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectInterest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ljava/nio/channels/SelectionKey;", "selectedKeys", "", "keys", "j", "(Ljava/util/Set;Ljava/util/Set;)V", C14170v8.h.f104159W, "i", "(Ljava/nio/channels/SelectionKey;)V", "Ljava/nio/channels/Selector;", "selector", "a", "(Ljava/nio/channels/Selector;Lio/ktor/network/selector/Selectable;)V", "attachment", "", "cause", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/selector/Selectable;Ljava/lang/Throwable;)V", "c", "(Ljava/nio/channels/Selector;Ljava/lang/Throwable;)V", "Ljava/nio/channels/spi/SelectorProvider;", "Ljava/nio/channels/spi/SelectorProvider;", "P", "()Ljava/nio/channels/spi/SelectorProvider;", IronSourceConstants.EVENTS_PROVIDER, "", "I", "e", "()I", "setPending", "(I)V", "pending", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "m", "cancelled", "newValue", "g", "(Ljava/nio/channels/SelectionKey;)Lio/ktor/network/selector/Selectable;", C13832nb.f102296q, "(Ljava/nio/channels/SelectionKey;Lio/ktor/network/selector/Selectable;)V", "subject", "ClosedSelectorCancellationException", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class SelectorManagerSupport implements SelectorManager {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SelectorProvider provider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int pending;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int cancelled;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/network/selector/SelectorManagerSupport$ClosedSelectorCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "()V", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ClosedSelectorCancellationException extends CancellationException {
        public ClosedSelectorCancellationException() {
            super("Closed selector");
        }
    }

    public SelectorManagerSupport() {
        SelectorProvider selectorProviderProvider = SelectorProvider.provider();
        Intrinsics.m151743i(selectorProviderProvider, "provider()");
        this.provider = selectorProviderProvider;
    }

    /* JADX INFO: renamed from: g */
    private final Selectable m147582g(SelectionKey selectionKey) {
        Object objAttachment = selectionKey.attachment();
        if (objAttachment instanceof Selectable) {
            return (Selectable) objAttachment;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private final void m147583n(SelectionKey selectionKey, Selectable selectable) {
        selectionKey.attach(selectable);
    }

    @Override // io.ktor.network.selector.SelectorManager
    /* JADX INFO: renamed from: P, reason: from getter */
    public final SelectorProvider getProvider() {
        return this.provider;
    }

    @Override // io.ktor.network.selector.SelectorManager
    /* JADX INFO: renamed from: U */
    public final Object mo147580U(Selectable selectable, SelectInterest selectInterest, Continuation continuation) throws IOException {
        int iMo147577f1 = selectable.mo147577f1();
        int flag = selectInterest.getFlag();
        if (selectable.isClosed()) {
            SelectorManagerSupportKt.m147594c();
            throw new KotlinNothingValueException();
        }
        if ((iMo147577f1 & flag) == 0) {
            SelectorManagerSupportKt.m147595d(iMo147577f1, flag);
            throw new KotlinNothingValueException();
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: io.ktor.network.selector.SelectorManagerSupport$select$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
            }
        });
        selectable.getSuspensions().m147542f(selectInterest, cancellableContinuationImpl);
        if (!cancellableContinuationImpl.isCancelled()) {
            mo147534k(selectable);
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: a */
    protected final void m147584a(Selector selector, Selectable selectable) {
        Intrinsics.m151744j(selector, "selector");
        Intrinsics.m151744j(selectable, "selectable");
        try {
            SelectableChannel channel = selectable.getChannel();
            SelectionKey selectionKeyKeyFor = channel.keyFor(selector);
            int iMo147577f1 = selectable.mo147577f1();
            if (selectionKeyKeyFor == null) {
                if (iMo147577f1 != 0) {
                    channel.register(selector, iMo147577f1, selectable);
                }
            } else if (selectionKeyKeyFor.interestOps() != iMo147577f1) {
                selectionKeyKeyFor.interestOps(iMo147577f1);
            }
            if (iMo147577f1 != 0) {
                this.pending++;
            }
        } catch (Throwable th) {
            SelectionKey selectionKeyKeyFor2 = selectable.getChannel().keyFor(selector);
            if (selectionKeyKeyFor2 != null) {
                selectionKeyKeyFor2.cancel();
            }
            m147585b(selectable, th);
        }
    }

    /* JADX INFO: renamed from: b */
    protected final void m147585b(Selectable attachment, Throwable cause) {
        Intrinsics.m151744j(attachment, "attachment");
        Intrinsics.m151744j(cause, "cause");
        InterestSuspensionsMap suspensions = attachment.getSuspensions();
        for (SelectInterest selectInterest : SelectInterest.INSTANCE.m147573a()) {
            CancellableContinuation cancellableContinuationM147544h = suspensions.m147544h(selectInterest);
            if (cancellableContinuationM147544h != null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationM147544h.resumeWith(Result.m150685b(ResultKt.m150694a(cause)));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected final void m147586c(Selector selector, Throwable cause) {
        Intrinsics.m151744j(selector, "selector");
        if (cause == null) {
            cause = new ClosedSelectorCancellationException();
        }
        Set<SelectionKey> setKeys = selector.keys();
        Intrinsics.m151743i(setKeys, "selector.keys()");
        for (SelectionKey selectionKey : setKeys) {
            try {
                if (selectionKey.isValid()) {
                    selectionKey.interestOps(0);
                }
            } catch (CancelledKeyException unused) {
            }
            Object objAttachment = selectionKey.attachment();
            Selectable selectable = objAttachment instanceof Selectable ? (Selectable) objAttachment : null;
            if (selectable != null) {
                m147585b(selectable, cause);
            }
            selectionKey.cancel();
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    protected final int getCancelled() {
        return this.cancelled;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final int getPending() {
        return this.pending;
    }

    /* JADX INFO: renamed from: i */
    protected final void m147589i(SelectionKey key) {
        CancellableContinuation cancellableContinuationM147543g;
        Intrinsics.m151744j(key, "key");
        try {
            int i3 = key.readyOps();
            int iInterestOps = key.interestOps();
            Selectable selectableM147582g = m147582g(key);
            if (selectableM147582g == null) {
                key.cancel();
                this.cancelled++;
                return;
            }
            InterestSuspensionsMap suspensions = selectableM147582g.getSuspensions();
            int[] iArrM147574b = SelectInterest.INSTANCE.m147574b();
            int length = iArrM147574b.length;
            for (int i4 = 0; i4 < length; i4++) {
                if ((iArrM147574b[i4] & i3) != 0 && (cancellableContinuationM147543g = suspensions.m147543g(i4)) != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationM147543g.resumeWith(Result.m150685b(Unit.f175455a));
                }
            }
            int i5 = (~i3) & iInterestOps;
            if (i5 != iInterestOps) {
                key.interestOps(i5);
            }
            if (i5 != 0) {
                this.pending++;
            }
        } catch (Throwable th) {
            key.cancel();
            this.cancelled++;
            Selectable selectableM147582g2 = m147582g(key);
            if (selectableM147582g2 != null) {
                m147585b(selectableM147582g2, th);
                m147583n(key, null);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    protected final void m147590j(Set selectedKeys, Set keys) {
        Intrinsics.m151744j(selectedKeys, "selectedKeys");
        Intrinsics.m151744j(keys, "keys");
        int size = selectedKeys.size();
        this.pending = keys.size() - size;
        this.cancelled = 0;
        if (size > 0) {
            Iterator it = selectedKeys.iterator();
            while (it.hasNext()) {
                m147589i((SelectionKey) it.next());
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    protected abstract void mo147534k(Selectable selectable);

    /* JADX INFO: renamed from: m */
    protected final void m147591m(int i3) {
        this.cancelled = i3;
    }
}
