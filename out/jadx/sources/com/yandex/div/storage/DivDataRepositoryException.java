package com.yandex.div.storage;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/storage/DivDataRepositoryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "JsonParsingException", "StorageException", "Lcom/yandex/div/storage/DivDataRepositoryException$JsonParsingException;", "Lcom/yandex/div/storage/DivDataRepositoryException$StorageException;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivDataRepositoryException extends Exception {

    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/yandex/div/storage/DivDataRepositoryException$JsonParsingException;", "Lcom/yandex/div/storage/DivDataRepositoryException;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class JsonParsingException extends DivDataRepositoryException {
    }

    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/yandex/div/storage/DivDataRepositoryException$StorageException;", "Lcom/yandex/div/storage/DivDataRepositoryException;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class StorageException extends DivDataRepositoryException {
    }
}
