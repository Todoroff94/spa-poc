import React, { useState, useEffect } from 'react';
import { fetchGridRecords, createGridRecord } from '../services/api';
import './Grid.css';

function Grid() {
  const [records, setRecords] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  

  const [sales, setSales] = useState('');
  const [carType, setCarType] = useState('');
  const [carDescription, setCarDescription] = useState('');

  const carTypeOptions = ['Sedan', 'SUV', 'Coupe', 'Convertible', 'Hatchback', 'Truck', 'Van'];

  useEffect(() => {
    loadRecords();
  }, []);

  const loadRecords = async () => {
    try {
      setLoading(true);
      setError(null);
      const data = await fetchGridRecords();
      setRecords(data);
    } catch (err) {
      setError('Failed to load grid records. Please make sure the backend is running.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleAddRecord = async (e) => {
    e.preventDefault();
    
    if (!sales || !carType || !carDescription) {
      alert('Please fill in all fields');
      return;
    }

    // Validate sales is a number
    const salesTrimmed = sales.trim();
    if (!salesTrimmed) {
      alert('Please enter a sales number');
      return;
    }

    const salesNumber = Number(salesTrimmed);
    if (isNaN(salesNumber) || !Number.isInteger(salesNumber) || salesNumber < 0) {
      alert('Sales must be a valid positive integer');
      return;
    }

    try {
      const newRecord = {
        sales: salesNumber,
        carType: carType.trim(),
        carDescription: carDescription.trim()
      };

      await createGridRecord(newRecord);
      

      setSales('');
      setCarType('');
      setCarDescription('');
      

      await loadRecords();
    } catch (err) {
      alert('Failed to add record. Please try again.');
      console.error(err);
    }
  };

  if (loading) {
    return <div className="grid-container">Loading...</div>;
  }

  return (
    <div className="grid-container">
      <h1>Car Sales Grid</h1>
      
      {error && <div className="error-message">{error}</div>}
      
      {}
      <form className="grid-form" onSubmit={handleAddRecord}>
        <div className="form-row">
          <div className="form-field">
            <label htmlFor="sales">Sales</label>
            <input
              type="number"
              id="sales"
              value={sales}
              onChange={(e) => setSales(e.target.value)}
              placeholder="Enter sales number"
              required
            />
          </div>
          
          <div className="form-field">
            <label htmlFor="carType">Car Type</label>
            <select
              id="carType"
              value={carType}
              onChange={(e) => setCarType(e.target.value)}
              required
            >
              <option value="">Select car type</option>
              {carTypeOptions.map((type) => (
                <option key={type} value={type}>
                  {type}
                </option>
              ))}
            </select>
          </div>
          
          <div className="form-field">
            <label htmlFor="carDescription">Description</label>
            <input
              type="text"
              id="carDescription"
              value={carDescription}
              onChange={(e) => setCarDescription(e.target.value)}
              placeholder="Enter car description"
              required
            />
          </div>
          
          <div className="form-field">
            <button type="submit" className="add-button">Add Entry</button>
          </div>
        </div>
      </form>

      <div className="grid-table-container">
        <table className="grid-table">
          <thead>
            <tr>
              <th>Sales</th>
              <th>Car Type</th>
              <th>Description</th>
            </tr>
          </thead>
          <tbody>
            {records.length === 0 ? (
              <tr>
                <td colSpan="3" className="empty-message">
                  No records found. Add your first entry above.
                </td>
              </tr>
            ) : (
              records.map((record) => (
                <tr key={record.id}>
                  <td>{record.sales}</td>
                  <td>{record.carType}</td>
                  <td>{record.carDescription}</td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default Grid;
