package org.apache.commons.p422io.serialization;

import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ValidatingObjectInputStream extends ObjectInputStream {

    /* JADX INFO: renamed from: b */
    private final List f185267b;

    /* JADX INFO: renamed from: c */
    private final List f185268c;

    /* JADX INFO: renamed from: a */
    private void m162991a(String str) throws InvalidClassException {
        Iterator it = this.f185268c.iterator();
        while (it.hasNext()) {
            if (((ClassNameMatcher) it.next()).mo162990a(str)) {
                m162992b(str);
            }
        }
        Iterator it2 = this.f185267b.iterator();
        while (it2.hasNext()) {
            if (((ClassNameMatcher) it2.next()).mo162990a(str)) {
                return;
            }
        }
        m162992b(str);
    }

    /* JADX INFO: renamed from: b */
    protected void m162992b(String str) throws InvalidClassException {
        throw new InvalidClassException("Class name not accepted: " + str);
    }

    @Override // java.io.ObjectInputStream
    protected Class resolveClass(ObjectStreamClass objectStreamClass) throws InvalidClassException {
        m162991a(objectStreamClass.getName());
        return super.resolveClass(objectStreamClass);
    }
}
