package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
class OpReorderer {

    /* JADX INFO: renamed from: a */
    final Callback f46771a;

    /* JADX INFO: loaded from: classes9.dex */
    interface Callback {
        /* JADX INFO: renamed from: a */
        AdapterHelper.UpdateOp mo39553a(int i3, int i4, int i5, Object obj);

        /* JADX INFO: renamed from: b */
        void mo39554b(AdapterHelper.UpdateOp updateOp);
    }

    OpReorderer(Callback callback) {
        this.f46771a = callback;
    }

    /* JADX INFO: renamed from: a */
    private int m39961a(List list) {
        boolean z2 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((AdapterHelper.UpdateOp) list.get(size)).f46414a != 8) {
                z2 = true;
            } else if (z2) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private void m39962c(List list, int i3, AdapterHelper.UpdateOp updateOp, int i4, AdapterHelper.UpdateOp updateOp2) {
        int i5 = updateOp.f46417d;
        int i6 = updateOp2.f46415b;
        int i7 = i5 < i6 ? -1 : 0;
        int i8 = updateOp.f46415b;
        if (i8 < i6) {
            i7++;
        }
        if (i6 <= i8) {
            updateOp.f46415b = i8 + updateOp2.f46417d;
        }
        int i9 = updateOp2.f46415b;
        if (i9 <= i5) {
            updateOp.f46417d = i5 + updateOp2.f46417d;
        }
        updateOp2.f46415b = i9 + i7;
        list.set(i3, updateOp2);
        list.set(i4, updateOp);
    }

    /* JADX INFO: renamed from: d */
    private void m39963d(List list, int i3, int i4) {
        AdapterHelper.UpdateOp updateOp = (AdapterHelper.UpdateOp) list.get(i3);
        AdapterHelper.UpdateOp updateOp2 = (AdapterHelper.UpdateOp) list.get(i4);
        int i5 = updateOp2.f46414a;
        if (i5 == 1) {
            m39962c(list, i3, updateOp, i4, updateOp2);
        } else if (i5 == 2) {
            m39965e(list, i3, updateOp, i4, updateOp2);
        } else {
            if (i5 != 4) {
                return;
            }
            m39966f(list, i3, updateOp, i4, updateOp2);
        }
    }

    /* JADX INFO: renamed from: b */
    void m39964b(List list) {
        while (true) {
            int iM39961a = m39961a(list);
            if (iM39961a == -1) {
                return;
            } else {
                m39963d(list, iM39961a, iM39961a + 1);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m39965e(List list, int i3, AdapterHelper.UpdateOp updateOp, int i4, AdapterHelper.UpdateOp updateOp2) {
        boolean z2;
        int i5 = updateOp.f46415b;
        int i6 = updateOp.f46417d;
        boolean z3 = false;
        if (i5 < i6) {
            if (updateOp2.f46415b == i5 && updateOp2.f46417d == i6 - i5) {
                z2 = false;
                z3 = true;
            } else {
                z2 = false;
            }
        } else if (updateOp2.f46415b == i6 + 1 && updateOp2.f46417d == i5 - i6) {
            z2 = true;
            z3 = true;
        } else {
            z2 = true;
        }
        int i7 = updateOp2.f46415b;
        if (i6 < i7) {
            updateOp2.f46415b = i7 - 1;
        } else {
            int i8 = updateOp2.f46417d;
            if (i6 < i7 + i8) {
                updateOp2.f46417d = i8 - 1;
                updateOp.f46414a = 2;
                updateOp.f46417d = 1;
                if (updateOp2.f46417d == 0) {
                    list.remove(i4);
                    this.f46771a.mo39554b(updateOp2);
                    return;
                }
                return;
            }
        }
        int i9 = updateOp.f46415b;
        int i10 = updateOp2.f46415b;
        AdapterHelper.UpdateOp updateOpMo39553a = null;
        if (i9 <= i10) {
            updateOp2.f46415b = i10 + 1;
        } else {
            int i11 = updateOp2.f46417d;
            if (i9 < i10 + i11) {
                updateOpMo39553a = this.f46771a.mo39553a(2, i9 + 1, (i10 + i11) - i9, null);
                updateOp2.f46417d = updateOp.f46415b - updateOp2.f46415b;
            }
        }
        if (z3) {
            list.set(i3, updateOp2);
            list.remove(i4);
            this.f46771a.mo39554b(updateOp);
            return;
        }
        if (z2) {
            if (updateOpMo39553a != null) {
                int i12 = updateOp.f46415b;
                if (i12 > updateOpMo39553a.f46415b) {
                    updateOp.f46415b = i12 - updateOpMo39553a.f46417d;
                }
                int i13 = updateOp.f46417d;
                if (i13 > updateOpMo39553a.f46415b) {
                    updateOp.f46417d = i13 - updateOpMo39553a.f46417d;
                }
            }
            int i14 = updateOp.f46415b;
            if (i14 > updateOp2.f46415b) {
                updateOp.f46415b = i14 - updateOp2.f46417d;
            }
            int i15 = updateOp.f46417d;
            if (i15 > updateOp2.f46415b) {
                updateOp.f46417d = i15 - updateOp2.f46417d;
            }
        } else {
            if (updateOpMo39553a != null) {
                int i16 = updateOp.f46415b;
                if (i16 >= updateOpMo39553a.f46415b) {
                    updateOp.f46415b = i16 - updateOpMo39553a.f46417d;
                }
                int i17 = updateOp.f46417d;
                if (i17 >= updateOpMo39553a.f46415b) {
                    updateOp.f46417d = i17 - updateOpMo39553a.f46417d;
                }
            }
            int i18 = updateOp.f46415b;
            if (i18 >= updateOp2.f46415b) {
                updateOp.f46415b = i18 - updateOp2.f46417d;
            }
            int i19 = updateOp.f46417d;
            if (i19 >= updateOp2.f46415b) {
                updateOp.f46417d = i19 - updateOp2.f46417d;
            }
        }
        list.set(i3, updateOp2);
        if (updateOp.f46415b != updateOp.f46417d) {
            list.set(i4, updateOp);
        } else {
            list.remove(i4);
        }
        if (updateOpMo39553a != null) {
            list.add(i3, updateOpMo39553a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    void m39966f(List list, int i3, AdapterHelper.UpdateOp updateOp, int i4, AdapterHelper.UpdateOp updateOp2) {
        AdapterHelper.UpdateOp updateOpMo39553a;
        int i5;
        int i6;
        int i7;
        int i8 = updateOp.f46417d;
        int i9 = updateOp2.f46415b;
        AdapterHelper.UpdateOp updateOpMo39553a2 = null;
        if (i8 >= i9) {
            int i10 = updateOp2.f46417d;
            if (i8 < i9 + i10) {
                updateOp2.f46417d = i10 - 1;
                updateOpMo39553a = this.f46771a.mo39553a(4, updateOp.f46415b, 1, updateOp2.f46416c);
            }
            i5 = updateOp.f46415b;
            i6 = updateOp2.f46415b;
            if (i5 <= i6) {
                updateOp2.f46415b = i6 + 1;
            } else {
                i7 = updateOp2.f46417d;
                if (i5 < i6 + i7) {
                    int i11 = (i6 + i7) - i5;
                    updateOpMo39553a2 = this.f46771a.mo39553a(4, i5 + 1, i11, updateOp2.f46416c);
                    updateOp2.f46417d -= i11;
                }
            }
            list.set(i4, updateOp);
            if (updateOp2.f46417d > 0) {
                list.set(i3, updateOp2);
            } else {
                list.remove(i3);
                this.f46771a.mo39554b(updateOp2);
            }
            if (updateOpMo39553a != null) {
                list.add(i3, updateOpMo39553a);
            }
            if (updateOpMo39553a2 != null) {
                list.add(i3, updateOpMo39553a2);
            }
        }
        updateOp2.f46415b = i9 - 1;
        updateOpMo39553a = null;
        i5 = updateOp.f46415b;
        i6 = updateOp2.f46415b;
        if (i5 <= i6) {
            updateOp2.f46415b = i6 + 1;
        } else {
            i7 = updateOp2.f46417d;
            if (i5 < i6 + i7) {
                int i12 = (i6 + i7) - i5;
                updateOpMo39553a2 = this.f46771a.mo39553a(4, i5 + 1, i12, updateOp2.f46416c);
                updateOp2.f46417d -= i12;
            }
        }
        list.set(i4, updateOp);
        if (updateOp2.f46417d > 0) {
            list.set(i3, updateOp2);
        } else {
            list.remove(i3);
            this.f46771a.mo39554b(updateOp2);
        }
        if (updateOpMo39553a != null) {
            list.add(i3, updateOpMo39553a);
        }
        if (updateOpMo39553a2 != null) {
            list.add(i3, updateOpMo39553a2);
        }
    }
}
