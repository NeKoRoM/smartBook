package com.google.firebase.database.core.utilities;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class TreeNode<T> {

    /* JADX INFO: renamed from: a */
    public Map f90658a = new HashMap();

    /* JADX INFO: renamed from: b */
    public Object f90659b;

    /* JADX INFO: renamed from: a */
    String m84581a(String str) {
        String string = str + "<value>: " + this.f90659b + "\n";
        if (this.f90658a.isEmpty()) {
            return string + str + "<empty>";
        }
        for (Map.Entry entry : this.f90658a.entrySet()) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(str);
            sb.append(entry.getKey());
            sb.append(":\n");
            sb.append(((TreeNode) entry.getValue()).m84581a(str + "\t"));
            sb.append("\n");
            string = sb.toString();
        }
        return string;
    }
}
