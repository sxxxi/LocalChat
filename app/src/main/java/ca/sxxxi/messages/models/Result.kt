package ca.sxxxi.messages.models

import java.lang.Exception

sealed interface Result<out S, out E> {
	data class Success<S>(val load: S): Result<S, Nothing>
	data class Error<E>(val message: E): Result<Nothing, E>
}