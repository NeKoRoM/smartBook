package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes8.dex */
interface ThreadUtil<T> {

    /* JADX INFO: loaded from: classes11.dex */
    public interface BackgroundCallback<T> {
        /* JADX INFO: renamed from: a */
        void mo39613a(int i3, int i4, int i5, int i6, int i7);

        /* JADX INFO: renamed from: b */
        void mo39614b(int i3, int i4);

        /* JADX INFO: renamed from: c */
        void mo39615c(int i3);

        /* JADX INFO: renamed from: d */
        void mo39616d(TileList.Tile tile);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface MainThreadCallback<T> {
        /* JADX INFO: renamed from: a */
        void mo39603a(int i3, int i4);

        /* JADX INFO: renamed from: b */
        void mo39604b(int i3, int i4);

        /* JADX INFO: renamed from: c */
        void mo39605c(int i3, TileList.Tile tile);
    }
}
