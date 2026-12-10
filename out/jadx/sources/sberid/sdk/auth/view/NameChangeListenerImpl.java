package sberid.sdk.auth.view;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import sberid.sdk.auth.service.NameChangeListener;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lsberid/sdk/auth/view/NameChangeListenerImpl;", "Lsberid/sdk/auth/service/NameChangeListener;", "", "name", "", "a", "(Ljava/lang/String;)V", "Ljava/lang/ref/WeakReference;", "Lsberid/sdk/auth/view/SberIDButton;", "Ljava/lang/ref/WeakReference;", "sberIDButton", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class NameChangeListenerImpl implements NameChangeListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WeakReference sberIDButton;

    /* JADX INFO: renamed from: a */
    public void m167422a(String name) {
        SberIDButton sberIDButton = (SberIDButton) this.sberIDButton.get();
        if (sberIDButton != null) {
            sberIDButton.m167449q(name);
        }
    }
}
