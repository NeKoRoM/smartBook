package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes14.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public enum StandardSystemProperty {
    JAVA_VERSION("java.version"),
    JAVA_VENDOR("java.vendor"),
    JAVA_VENDOR_URL("java.vendor.url"),
    JAVA_HOME("java.home"),
    JAVA_VM_SPECIFICATION_VERSION("java.vm.specification.version"),
    JAVA_VM_SPECIFICATION_VENDOR("java.vm.specification.vendor"),
    JAVA_VM_SPECIFICATION_NAME("java.vm.specification.name"),
    JAVA_VM_VERSION("java.vm.version"),
    JAVA_VM_VENDOR("java.vm.vendor"),
    JAVA_VM_NAME("java.vm.name"),
    JAVA_SPECIFICATION_VERSION("java.specification.version"),
    JAVA_SPECIFICATION_VENDOR("java.specification.vendor"),
    JAVA_SPECIFICATION_NAME("java.specification.name"),
    JAVA_CLASS_VERSION("java.class.version"),
    JAVA_CLASS_PATH("java.class.path"),
    JAVA_LIBRARY_PATH("java.library.path"),
    JAVA_IO_TMPDIR("java.io.tmpdir"),
    JAVA_COMPILER("java.compiler"),
    JAVA_EXT_DIRS("java.ext.dirs"),
    OS_NAME("os.name"),
    OS_ARCH("os.arch"),
    OS_VERSION("os.version"),
    FILE_SEPARATOR("file.separator"),
    PATH_SEPARATOR("path.separator"),
    LINE_SEPARATOR("line.separator"),
    USER_NAME("user.name"),
    USER_HOME("user.home"),
    USER_DIR("user.dir");


    /* JADX INFO: renamed from: b */
    private final String f86105b;

    StandardSystemProperty(String str) {
        this.f86105b = str;
    }

    /* JADX INFO: renamed from: b */
    public String m79354b() {
        return this.f86105b;
    }

    /* JADX INFO: renamed from: c */
    public String m79355c() {
        return System.getProperty(this.f86105b);
    }

    @Override // java.lang.Enum
    public String toString() {
        String strM79354b = m79354b();
        String strM79355c = m79355c();
        StringBuilder sb = new StringBuilder(String.valueOf(strM79354b).length() + 1 + String.valueOf(strM79355c).length());
        sb.append(strM79354b);
        sb.append(C14170v8.i.f104242b);
        sb.append(strM79355c);
        return sb.toString();
    }
}
