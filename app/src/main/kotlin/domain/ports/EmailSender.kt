package com.dessinemoiunalpaga.website.domain.ports

import com.dessinemoiunalpaga.website.domain.Email

fun interface EmailSender {

    /**
     * @throws MailException when an error occurs trying to send an email
     */
    suspend fun send(email: Email)
}

class MailException(cause: Throwable?) : Exception(cause)
