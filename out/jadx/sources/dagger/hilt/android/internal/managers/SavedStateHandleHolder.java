package dagger.hilt.android.internal.managers;

import android.os.Bundle;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.SavedStateHandleSupport;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p504lifecycle.viewmodel.MutableCreationExtras;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes11.dex */
public final class SavedStateHandleHolder {

    /* JADX INFO: renamed from: a */
    private CreationExtras f162362a;

    /* JADX INFO: renamed from: b */
    private SavedStateHandle f162363b;

    /* JADX INFO: renamed from: c */
    private final boolean f162364c;

    SavedStateHandleHolder(CreationExtras creationExtras) {
        this.f162364c = creationExtras == null;
        this.f162362a = creationExtras;
    }

    /* JADX INFO: renamed from: a */
    public void m143759a() {
        this.f162362a = null;
    }

    /* JADX INFO: renamed from: b */
    SavedStateHandle m143760b() {
        ThreadUtil.m143732a();
        Preconditions.m143788c(!this.f162364c, "Activity that does not extend ComponentActivity cannot use SavedStateHandle", new Object[0]);
        SavedStateHandle savedStateHandle = this.f162363b;
        if (savedStateHandle != null) {
            return savedStateHandle;
        }
        Preconditions.m143787b(this.f162362a, "The first access to SavedStateHandle should happen between super.onCreate() and super.onDestroy()");
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(this.f162362a);
        mutableCreationExtras.m31557c(SavedStateHandleSupport.f38328c, Bundle.EMPTY);
        this.f162362a = mutableCreationExtras;
        SavedStateHandle savedStateHandleM31443a = SavedStateHandleSupport.m31443a(mutableCreationExtras);
        this.f162363b = savedStateHandleM31443a;
        this.f162362a = null;
        return savedStateHandleM31443a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m143761c() {
        return this.f162363b == null && this.f162362a == null;
    }

    /* JADX INFO: renamed from: d */
    public void m143762d(CreationExtras creationExtras) {
        if (this.f162363b != null) {
            return;
        }
        this.f162362a = creationExtras;
    }
}
