package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: loaded from: classes5.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {

    /* JADX INFO: renamed from: u */
    private final ListView f36221u;

    public ListViewAutoScrollHelper(ListView listView) {
        super(listView);
        this.f36221u = listView;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* JADX INFO: renamed from: a */
    public boolean mo28620a(int i3) {
        return false;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* JADX INFO: renamed from: b */
    public boolean mo28621b(int i3) {
        ListView listView = this.f36221u;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i4 = firstVisiblePosition + childCount;
        if (i3 > 0) {
            if (i4 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i3 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* JADX INFO: renamed from: j */
    public void mo28623j(int i3, int i4) {
        this.f36221u.scrollListBy(i4);
    }
}
