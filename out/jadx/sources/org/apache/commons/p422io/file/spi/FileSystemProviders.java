package org.apache.commons.p422io.file.spi;

import java.nio.file.spi.FileSystemProvider;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FileSystemProviders {

    /* JADX INFO: renamed from: b */
    private static final FileSystemProviders f184754b = new FileSystemProviders(FileSystemProvider.installedProviders());

    /* JADX INFO: renamed from: a */
    private final List f184755a;

    private FileSystemProviders(List list) {
        this.f184755a = list == null ? Collections.emptyList() : list;
    }
}
