import { useState } from 'react';
import {
  Alert,
  Box,
  Button,
  Card,
  CardContent,
  Container,
  Grid,
  Paper,
  TextField,
  Typography,
} from '@mui/material';
import api from '../api/axios';

export default function RecommendationPage() {
  const [birthDate, setBirthDate] = useState('');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setError('');
    setResult(null);
    setLoading(true);

    try {
      const response = await api.post('/api/recommend', { birthDate });
      setResult(response.data);
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to get recommendation.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Container maxWidth="md">
      <Paper elevation={3} sx={{ p: 4 }}>
        <Typography variant="h4" gutterBottom>
          Gemstone Recommendation
        </Typography>
        <Typography variant="body2" color="text.secondary" sx={{ mb: 3 }}>
          Enter your birth date to discover your zodiac gemstone.
        </Typography>

        {error && (
          <Alert severity="error" sx={{ mb: 2 }}>
            {error}
          </Alert>
        )}

        <Box component="form" onSubmit={handleSubmit} sx={{ mb: 4 }}>
          <TextField
            fullWidth
            label="Birth Date"
            type="date"
            InputLabelProps={{ shrink: true }}
            value={birthDate}
            onChange={(e) => setBirthDate(e.target.value)}
            required
            sx={{ maxWidth: 300 }}
          />
          <Button
            type="submit"
            variant="contained"
            sx={{ mt: 2, display: 'block' }}
            disabled={loading}
          >
            {loading ? 'Loading...' : 'Get Recommendation'}
          </Button>
        </Box>

        {result && (
          <Card variant="outlined">
            <CardContent>
              <Typography variant="h5" gutterBottom>
                Your Recommendation
              </Typography>
              <Grid container spacing={2}>
                <Grid item xs={12} sm={6}>
                  <Typography><strong>Zodiac Sign:</strong> {result.zodiacSign}</Typography>
                </Grid>
                <Grid item xs={12} sm={6}>
                  <Typography><strong>Gemstone:</strong> {result.gemstone}</Typography>
                </Grid>
                <Grid item xs={12} sm={6}>
                  <Typography><strong>Color:</strong> {result.color}</Typography>
                </Grid>
                <Grid item xs={12} sm={6}>
                  <Typography><strong>Planet:</strong> {result.planet}</Typography>
                </Grid>
                <Grid item xs={12}>
                  <Typography><strong>Benefits:</strong> {result.benefits}</Typography>
                </Grid>
              </Grid>
            </CardContent>
          </Card>
        )}
      </Paper>
    </Container>
  );
}
