from sum_positive import sum_positive
import pytest

def test_sum_positive():
    assert sum_positive([1, 2, 3]) == 6
    assert sum_positive([10, 0, 5]) == 15

def test_empty_list():
    assert sum_positive([]) == 0

def test_negative_numbers():
    with pytest.raises(ValueError):
        sum_positive([1, -2, 3])