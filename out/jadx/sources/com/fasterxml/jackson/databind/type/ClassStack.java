package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes14.dex */
public final class ClassStack {

    /* JADX INFO: renamed from: a */
    protected final ClassStack f71414a;

    /* JADX INFO: renamed from: b */
    protected final Class f71415b;

    /* JADX INFO: renamed from: c */
    private ArrayList f71416c;

    private ClassStack(ClassStack classStack, Class cls) {
        this.f71414a = classStack;
        this.f71415b = cls;
    }

    public ClassStack(Class cls) {
        this(null, cls);
    }

    /* JADX INFO: renamed from: a */
    public void m65341a(ResolvedRecursiveType resolvedRecursiveType) {
        if (this.f71416c == null) {
            this.f71416c = new ArrayList();
        }
        this.f71416c.add(resolvedRecursiveType);
    }

    /* JADX INFO: renamed from: b */
    public ClassStack m65342b(Class cls) {
        return new ClassStack(this, cls);
    }

    /* JADX INFO: renamed from: c */
    public ClassStack m65343c(Class cls) {
        if (this.f71415b == cls) {
            return this;
        }
        for (ClassStack classStack = this.f71414a; classStack != null; classStack = classStack.f71414a) {
            if (classStack.f71415b == cls) {
                return classStack;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m65344d(JavaType javaType) {
        ArrayList arrayList = this.f71416c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ResolvedRecursiveType) it.next()).m65386e0(javaType);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ClassStack (self-refs: ");
        ArrayList arrayList = this.f71416c;
        sb.append(arrayList == null ? "0" : String.valueOf(arrayList.size()));
        sb.append(')');
        for (ClassStack classStack = this; classStack != null; classStack = classStack.f71414a) {
            sb.append(' ');
            sb.append(classStack.f71415b.getName());
        }
        sb.append(']');
        return sb.toString();
    }
}
