import pytest
from sum_positive import sum_positive

def test_sum_positive_numbers():
    assert sum_positive([1, 2, 3, 4, 5]) == 15

def test_empty_list():
    assert sum_positive([]) == 0

def test_raises_on_negative():
    with pytest.raises(ValueError):
        sum_positive([1, -2, 3])

def test_single_zero():
    assert sum_positive([0]) == 0
