package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class RolloutAssignmentList {

    /* JADX INFO: renamed from: a */
    private final List f89378a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final int f89379b;

    public RolloutAssignmentList(int i3) {
        this.f89379b = i3;
    }

    /* JADX INFO: renamed from: a */
    public List m83111a() {
        List listM83112b = m83112b();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < listM83112b.size(); i3++) {
            arrayList.add(((RolloutAssignment) listM83112b.get(i3)).m83110h());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public synchronized List m83112b() {
        return Collections.unmodifiableList(new ArrayList(this.f89378a));
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m83113c(List list) {
        this.f89378a.clear();
        if (list.size() <= this.f89379b) {
            return this.f89378a.addAll(list);
        }
        Logger.m82701f().m82710k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f89379b);
        return this.f89378a.addAll(list.subList(0, this.f89379b));
    }
}
