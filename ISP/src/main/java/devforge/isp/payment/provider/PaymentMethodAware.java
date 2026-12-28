package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;

/**
 * Общий контракт для провайдеров, которые могут сообщить,
 * к какому способу оплаты они относятся.
 *
 * <p>Выделен как подготовка к разделению широкого
 * {@link PaymentProvider} на специализированные интерфейсы.
 * Специализированные контракты ({@code Payable}, {@code PaymentStatusReader},
 * {@code Refundable}) будут наследоваться от этого интерфейса, чтобы
 * не дублировать метод {@link #method()} в каждом из них.</p>
 *
 * <p>Обратите внимание: {@code Holdable}, {@code CardStorable} и
 * {@code RecurringChargeable} <b>не</b> будут наследоваться от
 * {@code PaymentMethodAware} — для них реестр по способу оплаты
 * не строится.</p>
 */
public interface PaymentMethodAware {

    PaymentMethod method();
}