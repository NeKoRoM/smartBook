package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes9.dex */
class ViewInfoStore {

    /* JADX INFO: renamed from: a */
    final SimpleArrayMap f46941a = new SimpleArrayMap();

    /* JADX INFO: renamed from: b */
    final LongSparseArray f46942b = new LongSparseArray();

    /* JADX INFO: loaded from: classes10.dex */
    static class InfoRecord {

        /* JADX INFO: renamed from: d */
        static Pools.Pool f46943d = new Pools.SimplePool(20);

        /* JADX INFO: renamed from: a */
        int f46944a;

        /* JADX INFO: renamed from: b */
        RecyclerView.ItemAnimator.ItemHolderInfo f46945b;

        /* JADX INFO: renamed from: c */
        RecyclerView.ItemAnimator.ItemHolderInfo f46946c;

        private InfoRecord() {
        }

        /* JADX INFO: renamed from: a */
        static void m40295a() {
            while (f46943d.mo27660a() != null) {
            }
        }

        /* JADX INFO: renamed from: b */
        static InfoRecord m40296b() {
            InfoRecord infoRecord = (InfoRecord) f46943d.mo27660a();
            return infoRecord == null ? new InfoRecord() : infoRecord;
        }

        /* JADX INFO: renamed from: c */
        static void m40297c(InfoRecord infoRecord) {
            infoRecord.f46944a = 0;
            infoRecord.f46945b = null;
            infoRecord.f46946c = null;
            f46943d.mo27661b(infoRecord);
        }
    }

    interface ProcessCallback {
        /* JADX INFO: renamed from: a */
        void mo39991a(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: b */
        void mo39992b(RecyclerView.ViewHolder viewHolder);

        /* JADX INFO: renamed from: c */
        void mo39993c(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: d */
        void mo39994d(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);
    }

    ViewInfoStore() {
    }

    /* JADX INFO: renamed from: l */
    private RecyclerView.ItemAnimator.ItemHolderInfo m40278l(RecyclerView.ViewHolder viewHolder, int i3) {
        InfoRecord infoRecord;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int iM2628d = this.f46941a.m2628d(viewHolder);
        if (iM2628d >= 0 && (infoRecord = (InfoRecord) this.f46941a.m2633k(iM2628d)) != null) {
            int i4 = infoRecord.f46944a;
            if ((i4 & i3) != 0) {
                int i5 = (~i3) & i4;
                infoRecord.f46944a = i5;
                if (i3 == 4) {
                    itemHolderInfo = infoRecord.f46945b;
                } else {
                    if (i3 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    itemHolderInfo = infoRecord.f46946c;
                }
                if ((i5 & 12) == 0) {
                    this.f46941a.m2631i(iM2628d);
                    InfoRecord.m40297c(infoRecord);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    void m40279a(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordM40296b = (InfoRecord) this.f46941a.get(viewHolder);
        if (infoRecordM40296b == null) {
            infoRecordM40296b = InfoRecord.m40296b();
            this.f46941a.put(viewHolder, infoRecordM40296b);
        }
        infoRecordM40296b.f46944a |= 2;
        infoRecordM40296b.f46945b = itemHolderInfo;
    }

    /* JADX INFO: renamed from: b */
    void m40280b(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecordM40296b = (InfoRecord) this.f46941a.get(viewHolder);
        if (infoRecordM40296b == null) {
            infoRecordM40296b = InfoRecord.m40296b();
            this.f46941a.put(viewHolder, infoRecordM40296b);
        }
        infoRecordM40296b.f46944a |= 1;
    }

    /* JADX INFO: renamed from: c */
    void m40281c(long j3, RecyclerView.ViewHolder viewHolder) {
        this.f46942b.m2336m(j3, viewHolder);
    }

    /* JADX INFO: renamed from: d */
    void m40282d(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordM40296b = (InfoRecord) this.f46941a.get(viewHolder);
        if (infoRecordM40296b == null) {
            infoRecordM40296b = InfoRecord.m40296b();
            this.f46941a.put(viewHolder, infoRecordM40296b);
        }
        infoRecordM40296b.f46946c = itemHolderInfo;
        infoRecordM40296b.f46944a |= 8;
    }

    /* JADX INFO: renamed from: e */
    void m40283e(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordM40296b = (InfoRecord) this.f46941a.get(viewHolder);
        if (infoRecordM40296b == null) {
            infoRecordM40296b = InfoRecord.m40296b();
            this.f46941a.put(viewHolder, infoRecordM40296b);
        }
        infoRecordM40296b.f46945b = itemHolderInfo;
        infoRecordM40296b.f46944a |= 4;
    }

    /* JADX INFO: renamed from: f */
    void m40284f() {
        this.f46941a.clear();
        this.f46942b.m2328b();
    }

    /* JADX INFO: renamed from: g */
    RecyclerView.ViewHolder m40285g(long j3) {
        return (RecyclerView.ViewHolder) this.f46942b.m2331e(j3);
    }

    /* JADX INFO: renamed from: h */
    boolean m40286h(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.f46941a.get(viewHolder);
        return (infoRecord == null || (infoRecord.f46944a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    boolean m40287i(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.f46941a.get(viewHolder);
        return (infoRecord == null || (infoRecord.f46944a & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    void m40288j() {
        InfoRecord.m40295a();
    }

    /* JADX INFO: renamed from: k */
    public void m40289k(RecyclerView.ViewHolder viewHolder) {
        m40293p(viewHolder);
    }

    /* JADX INFO: renamed from: m */
    RecyclerView.ItemAnimator.ItemHolderInfo m40290m(RecyclerView.ViewHolder viewHolder) {
        return m40278l(viewHolder, 8);
    }

    /* JADX INFO: renamed from: n */
    RecyclerView.ItemAnimator.ItemHolderInfo m40291n(RecyclerView.ViewHolder viewHolder) {
        return m40278l(viewHolder, 4);
    }

    /* JADX INFO: renamed from: o */
    void m40292o(ProcessCallback processCallback) {
        for (int size = this.f46941a.getSize() - 1; size >= 0; size--) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.f46941a.m2629g(size);
            InfoRecord infoRecord = (InfoRecord) this.f46941a.m2631i(size);
            int i3 = infoRecord.f46944a;
            if ((i3 & 3) == 3) {
                processCallback.mo39992b(viewHolder);
            } else if ((i3 & 1) != 0) {
                RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo = infoRecord.f46945b;
                if (itemHolderInfo == null) {
                    processCallback.mo39992b(viewHolder);
                } else {
                    processCallback.mo39993c(viewHolder, itemHolderInfo, infoRecord.f46946c);
                }
            } else if ((i3 & 14) == 14) {
                processCallback.mo39991a(viewHolder, infoRecord.f46945b, infoRecord.f46946c);
            } else if ((i3 & 12) == 12) {
                processCallback.mo39994d(viewHolder, infoRecord.f46945b, infoRecord.f46946c);
            } else if ((i3 & 4) != 0) {
                processCallback.mo39993c(viewHolder, infoRecord.f46945b, null);
            } else if ((i3 & 8) != 0) {
                processCallback.mo39991a(viewHolder, infoRecord.f46945b, infoRecord.f46946c);
            }
            InfoRecord.m40297c(infoRecord);
        }
    }

    /* JADX INFO: renamed from: p */
    void m40293p(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.f46941a.get(viewHolder);
        if (infoRecord == null) {
            return;
        }
        infoRecord.f46944a &= -2;
    }

    /* JADX INFO: renamed from: q */
    void m40294q(RecyclerView.ViewHolder viewHolder) {
        for (int iM2339p = this.f46942b.m2339p() - 1; iM2339p >= 0; iM2339p--) {
            if (viewHolder == this.f46942b.m2340q(iM2339p)) {
                this.f46942b.m2338o(iM2339p);
                break;
            }
        }
        InfoRecord infoRecord = (InfoRecord) this.f46941a.remove(viewHolder);
        if (infoRecord != null) {
            InfoRecord.m40297c(infoRecord);
        }
    }
}
