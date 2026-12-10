package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: loaded from: classes3.dex */
class CursorFilter extends Filter {

    /* JADX INFO: renamed from: a */
    CursorFilterClient f36291a;

    interface CursorFilterClient {
        /* JADX INFO: renamed from: a */
        CharSequence mo1792a(Cursor cursor);

        /* JADX INFO: renamed from: b */
        void mo1793b(Cursor cursor);

        /* JADX INFO: renamed from: c */
        Cursor mo28806c();

        /* JADX INFO: renamed from: d */
        Cursor mo1794d(CharSequence charSequence);
    }

    CursorFilter(CursorFilterClient cursorFilterClient) {
        this.f36291a = cursorFilterClient;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f36291a.mo1792a((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo1794d = this.f36291a.mo1794d(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo1794d != null) {
            filterResults.count = cursorMo1794d.getCount();
            filterResults.values = cursorMo1794d;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo28806c = this.f36291a.mo28806c();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo28806c) {
            return;
        }
        this.f36291a.mo1793b((Cursor) obj);
    }
}
