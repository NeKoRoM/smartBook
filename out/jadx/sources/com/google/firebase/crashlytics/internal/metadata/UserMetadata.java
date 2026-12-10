package com.google.firebase.crashlytics.internal.metadata;

import androidx.compose.animation.core.AbstractC0565k;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import okio.Segment;

/* JADX INFO: loaded from: classes11.dex */
public class UserMetadata {

    /* JADX INFO: renamed from: a */
    private final MetaDataStore f89380a;

    /* JADX INFO: renamed from: b */
    private final CrashlyticsWorkers f89381b;

    /* JADX INFO: renamed from: c */
    private String f89382c;

    /* JADX INFO: renamed from: d */
    private final SerializeableKeysMap f89383d = new SerializeableKeysMap(false);

    /* JADX INFO: renamed from: e */
    private final SerializeableKeysMap f89384e = new SerializeableKeysMap(true);

    /* JADX INFO: renamed from: f */
    private final RolloutAssignmentList f89385f = new RolloutAssignmentList(128);

    /* JADX INFO: renamed from: g */
    private final AtomicMarkableReference f89386g = new AtomicMarkableReference(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    class SerializeableKeysMap {

        /* JADX INFO: renamed from: a */
        final AtomicMarkableReference f89387a;

        /* JADX INFO: renamed from: b */
        private final AtomicReference f89388b = new AtomicReference(null);

        /* JADX INFO: renamed from: c */
        private final boolean f89389c;

        public SerializeableKeysMap(boolean z2) {
            this.f89389c = z2;
            this.f89387a = new AtomicMarkableReference(new KeysMap(64, z2 ? Segment.SIZE : 1024), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m83134c() throws Throwable {
            this.f89388b.set(null);
            m83136e();
        }

        /* JADX INFO: renamed from: d */
        private void m83135d() {
            Runnable runnable = new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.d
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f89398b.m83134c();
                }
            };
            if (AbstractC0565k.m3758a(this.f89388b, null, runnable)) {
                UserMetadata.this.f89381b.diskWrite.m83006f(runnable);
            }
        }

        /* JADX INFO: renamed from: e */
        private void m83136e() throws Throwable {
            Map mapM83048a;
            synchronized (this) {
                try {
                    if (this.f89387a.isMarked()) {
                        mapM83048a = ((KeysMap) this.f89387a.getReference()).m83048a();
                        AtomicMarkableReference atomicMarkableReference = this.f89387a;
                        atomicMarkableReference.set((KeysMap) atomicMarkableReference.getReference(), false);
                    } else {
                        mapM83048a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapM83048a != null) {
                UserMetadata.this.f89380a.m83074q(UserMetadata.this.f89382c, mapM83048a, this.f89389c);
            }
        }

        /* JADX INFO: renamed from: b */
        public Map m83137b() {
            return ((KeysMap) this.f89387a.getReference()).m83048a();
        }

        /* JADX INFO: renamed from: f */
        public boolean m83138f(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((KeysMap) this.f89387a.getReference()).m83049d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f89387a;
                    atomicMarkableReference.set((KeysMap) atomicMarkableReference.getReference(), true);
                    m83135d();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public UserMetadata(String str, FileStore fileStore, CrashlyticsWorkers crashlyticsWorkers) {
        this.f89382c = str;
        this.f89380a = new MetaDataStore(fileStore);
        this.f89381b = crashlyticsWorkers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m83120k(String str, Map map, List list) throws Throwable {
        if (m83128j() != null) {
            this.f89380a.m83076s(str, m83128j());
        }
        if (!map.isEmpty()) {
            this.f89380a.m83073p(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        this.f89380a.m83075r(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m83121l(List list) throws Throwable {
        this.f89380a.m83075r(this.f89382c, list);
    }

    /* JADX INFO: renamed from: m */
    public static UserMetadata m83122m(String str, FileStore fileStore, CrashlyticsWorkers crashlyticsWorkers) {
        MetaDataStore metaDataStore = new MetaDataStore(fileStore);
        UserMetadata userMetadata = new UserMetadata(str, fileStore, crashlyticsWorkers);
        ((KeysMap) userMetadata.f89383d.f89387a.getReference()).m83050e(metaDataStore.m83070i(str, false));
        ((KeysMap) userMetadata.f89384e.f89387a.getReference()).m83050e(metaDataStore.m83070i(str, true));
        userMetadata.f89386g.set(metaDataStore.m83072k(str), false);
        userMetadata.f89385f.m83113c(metaDataStore.m83071j(str));
        return userMetadata;
    }

    /* JADX INFO: renamed from: n */
    public static String m83123n(String str, FileStore fileStore) {
        return new MetaDataStore(fileStore).m83072k(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m83124o() throws Throwable {
        boolean z2;
        String strM83128j;
        synchronized (this.f89386g) {
            try {
                z2 = false;
                if (this.f89386g.isMarked()) {
                    strM83128j = m83128j();
                    this.f89386g.set(strM83128j, false);
                    z2 = true;
                } else {
                    strM83128j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f89380a.m83076s(this.f89382c, strM83128j);
        }
    }

    /* JADX INFO: renamed from: g */
    public Map m83125g() {
        return this.f89383d.m83137b();
    }

    /* JADX INFO: renamed from: h */
    public Map m83126h() {
        return this.f89384e.m83137b();
    }

    /* JADX INFO: renamed from: i */
    public List m83127i() {
        return this.f89385f.m83111a();
    }

    /* JADX INFO: renamed from: j */
    public String m83128j() {
        return (String) this.f89386g.getReference();
    }

    /* JADX INFO: renamed from: p */
    public boolean m83129p(String str, String str2) {
        return this.f89384e.m83138f(str, str2);
    }

    /* JADX INFO: renamed from: q */
    public void m83130q(final String str) {
        synchronized (this.f89382c) {
            this.f89382c = str;
            final Map mapM83137b = this.f89383d.m83137b();
            final List listM83112b = this.f89385f.m83112b();
            this.f89381b.diskWrite.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.a
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f89391b.m83120k(str, mapM83137b, listM83112b);
                }
            });
        }
    }

    /* JADX INFO: renamed from: r */
    public void m83131r(String str) {
        String strM83047c = KeysMap.m83047c(str, 1024);
        synchronized (this.f89386g) {
            try {
                if (CommonUtils.m82776y(strM83047c, (String) this.f89386g.getReference())) {
                    return;
                }
                this.f89386g.set(strM83047c, true);
                this.f89381b.diskWrite.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.b
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f89395b.m83124o();
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m83132s(List list) {
        synchronized (this.f89385f) {
            try {
                if (!this.f89385f.m83113c(list)) {
                    return false;
                }
                final List listM83112b = this.f89385f.m83112b();
                this.f89381b.diskWrite.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.c
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f89396b.m83121l(listM83112b);
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
