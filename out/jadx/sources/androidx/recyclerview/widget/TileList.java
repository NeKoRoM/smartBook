package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
class TileList<T> {

    /* JADX INFO: renamed from: a */
    private final SparseArray f46928a;

    /* JADX INFO: renamed from: b */
    Tile f46929b;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Tile<T> {

        /* JADX INFO: renamed from: a */
        public final Object[] f46930a;

        /* JADX INFO: renamed from: b */
        public int f46931b;

        /* JADX INFO: renamed from: c */
        public int f46932c;

        /* JADX INFO: renamed from: d */
        Tile f46933d;

        Tile(Class cls, int i3) {
            this.f46930a = (Object[]) Array.newInstance((Class<?>) cls, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public Tile m40266a(Tile tile) {
        int iIndexOfKey = this.f46928a.indexOfKey(tile.f46931b);
        if (iIndexOfKey < 0) {
            this.f46928a.put(tile.f46931b, tile);
            return null;
        }
        Tile tile2 = (Tile) this.f46928a.valueAt(iIndexOfKey);
        this.f46928a.setValueAt(iIndexOfKey, tile);
        if (this.f46929b == tile2) {
            this.f46929b = tile;
        }
        return tile2;
    }

    /* JADX INFO: renamed from: b */
    public void m40267b() {
        this.f46928a.clear();
    }

    /* JADX INFO: renamed from: c */
    public Tile m40268c(int i3) {
        if (i3 < 0 || i3 >= this.f46928a.size()) {
            return null;
        }
        return (Tile) this.f46928a.valueAt(i3);
    }

    /* JADX INFO: renamed from: d */
    public Tile m40269d(int i3) {
        Tile tile = (Tile) this.f46928a.get(i3);
        if (this.f46929b == tile) {
            this.f46929b = null;
        }
        this.f46928a.delete(i3);
        return tile;
    }

    /* JADX INFO: renamed from: e */
    public int m40270e() {
        return this.f46928a.size();
    }
}
