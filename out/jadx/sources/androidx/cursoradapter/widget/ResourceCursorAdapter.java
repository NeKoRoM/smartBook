package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {

    /* JADX INFO: renamed from: l */
    private int f36292l;

    /* JADX INFO: renamed from: m */
    private int f36293m;

    /* JADX INFO: renamed from: n */
    private LayoutInflater f36294n;

    public ResourceCursorAdapter(Context context, int i3, Cursor cursor, boolean z2) {
        super(context, cursor, z2);
        this.f36293m = i3;
        this.f36292l = i3;
        this.f36294n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: g */
    public View mo28808g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f36294n.inflate(this.f36293m, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: h */
    public View mo1796h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f36294n.inflate(this.f36292l, viewGroup, false);
    }
}
