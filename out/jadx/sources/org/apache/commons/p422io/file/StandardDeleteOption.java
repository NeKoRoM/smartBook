package org.apache.commons.p422io.file;

import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes11.dex */
public enum StandardDeleteOption implements DeleteOption {
    OVERRIDE_READ_ONLY;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m162409c(DeleteOption deleteOption) {
        return OVERRIDE_READ_ONLY == deleteOption;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m162410d(DeleteOption[] deleteOptionArr) {
        if (IOUtils.m162246A(deleteOptionArr) == 0) {
            return false;
        }
        return Stream.of((Object[]) deleteOptionArr).anyMatch(new Predicate() { // from class: org.apache.commons.io.file.a0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StandardDeleteOption.m162409c((DeleteOption) obj);
            }
        });
    }
}
