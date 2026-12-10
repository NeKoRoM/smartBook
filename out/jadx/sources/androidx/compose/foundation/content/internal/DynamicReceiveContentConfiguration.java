package androidx.compose.foundation.content.internal;

import androidx.compose.foundation.content.ReceiveContentListener;
import androidx.compose.foundation.content.ReceiveContentNode;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\b¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/foundation/content/internal/DynamicReceiveContentConfiguration;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "Landroidx/compose/foundation/content/ReceiveContentNode;", "receiveContentNode", "<init>", "(Landroidx/compose/foundation/content/ReceiveContentNode;)V", "Landroidx/compose/foundation/content/ReceiveContentListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/foundation/content/ReceiveContentListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/content/ReceiveContentNode;", "e", "()Landroidx/compose/foundation/content/ReceiveContentNode;", "c", "Landroidx/compose/foundation/content/ReceiveContentListener;", "a", "receiveContentListener", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DynamicReceiveContentConfiguration extends ReceiveContentConfiguration {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReceiveContentNode receiveContentNode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReceiveContentListener receiveContentListener = new ReceiveContentListener() { // from class: androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration$receiveContentListener$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int nodeEnterCount;

        @Override // androidx.compose.foundation.content.ReceiveContentListener
        /* JADX INFO: renamed from: a */
        public void mo4267a() {
            int i3 = this.nodeEnterCount + 1;
            this.nodeEnterCount = i3;
            if (i3 == 1) {
                this.f6066b.getReceiveContentNode().getReceiveContentListener().mo4267a();
            }
            ReceiveContentListener receiveContentListenerM4293d = this.f6066b.m4293d();
            if (receiveContentListenerM4293d != null) {
                receiveContentListenerM4293d.mo4267a();
            }
        }

        @Override // androidx.compose.foundation.content.ReceiveContentListener
        /* JADX INFO: renamed from: b */
        public void mo4268b() {
            this.nodeEnterCount = 0;
            this.f6066b.getReceiveContentNode().getReceiveContentListener().mo4268b();
        }

        @Override // androidx.compose.foundation.content.ReceiveContentListener
        /* JADX INFO: renamed from: c */
        public TransferableContent mo4269c(TransferableContent transferableContent) {
            TransferableContent transferableContentMo4269c = this.f6066b.getReceiveContentNode().getReceiveContentListener().mo4269c(transferableContent);
            if (transferableContentMo4269c == null) {
                return null;
            }
            ReceiveContentListener receiveContentListenerM4293d = this.f6066b.m4293d();
            return receiveContentListenerM4293d == null ? transferableContentMo4269c : receiveContentListenerM4293d.mo4269c(transferableContentMo4269c);
        }

        @Override // androidx.compose.foundation.content.ReceiveContentListener
        /* JADX INFO: renamed from: d */
        public void mo4270d() {
            this.f6066b.getReceiveContentNode().getReceiveContentListener().mo4270d();
            this.nodeEnterCount = 0;
        }

        @Override // androidx.compose.foundation.content.ReceiveContentListener
        /* JADX INFO: renamed from: e */
        public void mo4271e() {
            int i3 = this.nodeEnterCount;
            int iD = RangesKt.m151903d(i3 - 1, 0);
            this.nodeEnterCount = iD;
            if (iD == 0 && i3 > 0) {
                this.f6066b.getReceiveContentNode().getReceiveContentListener().mo4271e();
            }
            ReceiveContentListener receiveContentListenerM4293d = this.f6066b.m4293d();
            if (receiveContentListenerM4293d != null) {
                receiveContentListenerM4293d.mo4271e();
            }
        }
    };

    public DynamicReceiveContentConfiguration(ReceiveContentNode receiveContentNode) {
        this.receiveContentNode = receiveContentNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final ReceiveContentListener m4293d() {
        ReceiveContentConfiguration receiveContentConfigurationM4298b = ReceiveContentConfigurationKt.m4298b(this.receiveContentNode);
        if (receiveContentConfigurationM4298b != null) {
            return receiveContentConfigurationM4298b.getReceiveContentListener();
        }
        return null;
    }

    @Override // androidx.compose.foundation.content.internal.ReceiveContentConfiguration
    /* JADX INFO: renamed from: a, reason: from getter */
    public ReceiveContentListener getReceiveContentListener() {
        return this.receiveContentListener;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ReceiveContentNode getReceiveContentNode() {
        return this.receiveContentNode;
    }
}
